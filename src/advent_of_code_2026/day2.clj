(ns advent-of-code-2026.day2
  (:gen-class)
  (:require
   [clojure.string :refer [split trim-newline]]))

(defn run-state
  [data]
  ; TODO: replace the integer based looping and get usage
  (loop [state (cycle ["r", "o", "y", "g", "b", "v"]) idx 0 answer 0]
    (if (< idx (count data))
      (let [next-waypoint (get data idx)
            ; NOTE: calling rest on the infinite seq to force an advancement if the next instruction happens to already be at the head
            dist (count (take-while #(not= % next-waypoint) (rest state))) dist (inc dist)]
        (recur (drop dist state) (inc idx) (+ answer dist))) answer)))

(defn solution [program-data] (run-state (split (trim-newline program-data) #"")))

