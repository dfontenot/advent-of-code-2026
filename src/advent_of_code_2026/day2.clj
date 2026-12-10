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

(defn solution [program-data] (run-state (split (trim-newline program-data) #"")))

