(ns advent-of-code-2026.day1
  (:gen-class)
  (:require
   [clojure.string :refer [split-lines]]))

(defn line-reducer [acc val]
  (let [num (Integer/parseInt val)]
    (if (contains? acc num)
      (assoc acc num (+ 1 (get acc num)))
      (assoc acc num 1))))

; ref: https://clojuredocs.org/clojure.core/sorted-map-by#example-542692d5c026201cdc327094
(defn by-key-val [coll asc]
  (into (sorted-map-by (fn [lhs rhs] (if asc (compare [(get coll lhs) lhs] [(get coll rhs) rhs])
                                         (compare [(get coll rhs) rhs] [(get coll lhs) lhs])))) coll))

(defn solution
  "day1 solution"
  [text-data asc]
  (let [occurrences
        (reduce line-reducer {} (split-lines text-data))
        top-three (take 3 (by-key-val occurrences asc))]
    (reduce * 1 (reduce (fn [acc val] (conj acc (nth val 0))) [] top-three))))

(defn day1-part1 [text-data] (solution text-data false))
(defn day1-part2 [text-data] (solution text-data true))

