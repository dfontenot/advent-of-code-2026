(ns advent-of-code-2026.day3
  (:gen-class)
  (:require [clojure.string :as s :refer [split]]))

; TODO: make this more efficient
(defn as-graph-nodes
  [text-data]
  (let [grid (map-indexed
              (fn [r line]
                (map-indexed
                 (fn [c ch] (if (= ch \#) (keyword (format "%s-%s" r c)) nil))
                 line))
              (s/split-lines text-data))
        width (count grid)
        height (count (first grid))
        nodes (set (remove nil? (flatten grid)))]
    {:width width, :height height, :nodes nodes}))

(defn node-pos [node]
  (let [parts (split (name node) #"-")]
    (if (not= (count parts) 2)
      (throw (AssertionError. "bad node"))
      {:row (first parts) :col (second parts)})))

(defn find-neighbors [graph node fnc]
  (let [nodes (get graph :nodes)]
    (if (not (contains? graph node))
      (throw (AssertionError. "no node"))
      (filter
       (fn [other]
         (let [other-pos (node-pos other) row (get other-pos :row) col (get other-pos :col)]
           (apply fnc row col)) nodes)))))

; TODO: less boilerplate to do this
(defn right-neighbors [graph node]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (find-neighbors graph node (fn [other-row other-col] (and (< col other-col) (= row other-row))))))

(defn down-neighbors [graph node]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (find-neighbors graph node (fn [other-row other-col] (and (= col other-col) (< row other-row))))))

(defn left-neighbors [graph node]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (find-neighbors graph node (fn [other-row other-col] (and (> col other-col) (= row other-row))))))

(defn up-neighbors [graph node]
  (let [pos (node-pos node) row (get pos :row) col (get pos :col)]
    (find-neighbors graph node (fn [other-row other-col] (and (= col other-col) (> row other-row))))))

; (defn dfs
;   [graph]
;   (let [graph-width (get graph :width) graph-height (get graph :height) nodes (get graph :nodes)]
;     (loop [frontier (seq nodes)
;            count 0]
;       (if (empty? frontier) count (let [node (first frontier)])))))

