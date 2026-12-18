(ns advent-of-code-2026.day3
  (:gen-class)
  (:require [clojure.string :as s :refer [split]]))

(defn as-node [row col] (keyword (format "%s-%s" row col)))

; TODO: make this more efficient
(defn as-graph-nodes
  [text-data]
  (let [grid (map-indexed
              (fn [r line]
                (map-indexed
                 (fn [c ch] (if (= ch \#) (as-node r c) nil))
                 line))
              (s/split-lines text-data))
        width (count grid)
        height (count (first grid))
        nodes (set (remove nil? (flatten grid)))]
    {:width width, :height height, :nodes nodes}))

(defn node-pos [node]
  (let [parts (split (name node) #"-")]
    (if (not= (count parts) 2)
      (throw (AssertionError. (format "bad node: %s" (prn node))))
      {:row (Integer/parseInt (first parts)) :col (Integer/parseInt (second parts))})))

; TODO: macro this
(defn node-right [node n]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (as-node row (+ col n))))

(defn node-left [node n]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (as-node row (- col n))))

(defn node-up [node n]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (as-node (- row n) col)))

(defn node-down [node n]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (as-node (+ row n) col)))

(defn node-dist [lhs rhs]
  (let [lhs-pos (node-pos lhs)
        lhs-row (get lhs-pos :row)
        lhs-col (get lhs-pos :col)
        rhs-pos (node-pos rhs)
        rhs-row (get rhs-pos :row)
        rhs-col (get rhs-pos :col)]
    (+ (abs (- lhs-col rhs-col)) (abs (- lhs-row rhs-row)))))

(defn find-neighbors [graph node fnc]
  (let [nodes (get graph :nodes)]
    (if (not (contains? nodes node))
      (throw (AssertionError. (format "no node: %s" (prn node))))
      (filter
       (fn [other]
         (let [other-pos (node-pos other) row (get other-pos :row) col (get other-pos :col)]
           (apply fnc (list row col)))) nodes))))

(defn right-neighbors [graph node]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (find-neighbors graph node (fn [other-row other-col] (and (< col other-col) (= row other-row))))))

(defn dfs
  [graph]
  (let [nodes (get graph :nodes)]
    (loop [frontier (map (fn [node] {:node node :dist nil :state nil}) nodes)
           count 0]
      (if (empty? frontier)
        count
        (let [node-with-state (first frontier)
              frontier-rest (rest frontier)
              node (get node-with-state :node)
              dist (get node-with-state :dist)
              state (get node-with-state :state)]
          (case state
            nil (let [neighbors (right-neighbors graph node)
                      new-frontier (map (fn [new-node] {:node new-node :dist (node-dist new-node node) :state :right}) neighbors)]
                  (recur (concat new-frontier frontier-rest) count))
            :right (let [potential-node (node-down node dist)]
                     (if (contains? nodes potential-node)
                       (recur (conj frontier-rest {:node potential-node :dist dist :state :down}) count)
                       (recur frontier-rest count)))
            :down (let [potential-node (node-left node dist)]
                    (if (contains? nodes potential-node)
                      (recur (conj frontier-rest {:node potential-node :dist dist :state :up}) count)
                      (recur frontier-rest count)))
            :up (let [potential-node (node-up node dist)]
                  (if (contains? nodes potential-node)
                    (recur frontier-rest (inc count))
                    (recur frontier-rest count)))))))))

(defn solution [text-data] (dfs (as-graph-nodes text-data)))

