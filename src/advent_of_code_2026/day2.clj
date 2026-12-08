(ns advent-of-code-2026.day2
  (:gen-class)
  (:require
   [clojure.string :refer [split trim-newline]]))

(defn run-state
  [data]
  (loop [state (cycle ["r", "o", "y", "g", "b", "v"]) idx 0 answer 0]
    (if (< idx (count data))
      (let [next-waypoint (get data idx)
            dist (count (take-while #(not= % next-waypoint) state))]
        (recur (drop dist state) (inc idx) (+ answer dist))) answer)))

(defn solution [program-data] (run-state (split (trim-newline program-data) #"")))

