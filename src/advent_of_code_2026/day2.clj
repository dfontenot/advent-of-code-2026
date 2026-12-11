(ns advent-of-code-2026.day2
  (:gen-class)
  (:require
   [clojure.string :refer [split trim-newline]]))

(defn run-state
  [data]
  (loop [state (cycle ["r" "o" "y" "g" "b" "v"]) input data answer 0]
    (let [next-waypoint (first input) rst (rest input)]
      (if (nil? next-waypoint) answer
          (let [dist (count (take-while #(not= % next-waypoint) (rest state))) dist (inc dist)]
            (recur (drop dist state) rst (+ answer dist)))))))

; probably a more efficient way to do this, but is somewhat generic
(defn waypoint-dist [cur-location next-waypoint]
  ; TODO: makes more sense to coerce to character and throw if can't
  (let [loc (str cur-location) waypoint (str next-waypoint) waypoints (cycle ["r" "o" "y" "g" "b" "v"])]
    (inc (count (take-while #(not= % waypoint) (drop 1 (drop-while #(not= % loc) waypoints)))))))

(def waypoint-dist-memo (memoize waypoint-dist))

(defn decrement-or-evict [hm key]
  (reduce (fn [acc k]
            (let [cur-val (get hm k)]
              (if (nil? cur-val) (throw (AssertionError. "no"))
                  (if (= k key)
                    (if (= cur-val 1)
                      acc (assoc acc k (dec cur-val)))
                    (assoc acc k cur-val))))) {} (keys hm)))

(defn rewrite [data]
  (loop [freq (frequencies data) program '() location "r"]
    (let [keyz (keys freq)]
      ; TODO: consistently use chars where appropriate
      (if (empty? keyz) (apply str (reverse program))
          (let [next-waypoint (second (reduce (fn [acc waypoint]
                                                (let [dist (waypoint-dist-memo location waypoint)]
                                                  (if (> dist (first acc)) (list dist waypoint) acc))) '(-1 "z") keyz))]
            ; TODO: could be more efficient with sorted data structures
            (recur (decrement-or-evict freq next-waypoint) (cons next-waypoint program) next-waypoint))))))

(defn letters [program-data] (split (trim-newline program-data) #""))

(defn part-a-solution [program-data] (run-state (letters program-data)))

