(ns advent-of-code-2026.core
  (:gen-class)
  (:require
   [clojure.java.io :as io]
   [clojure.string :refer [split-lines]]))

(def data-file (io/resource "day1.txt"))

(defn line-reducer [acc val]
  (let [num (Integer/parseInt val)]
    (if (contains? acc num)
      (assoc acc num (+ 1 (get acc num)))
      (assoc acc num 1))))

(defmacro key-val-cmp [asc coll lhs rhs]
  (if asc `(compare [(get ~coll ~lhs) ~lhs] [(get ~coll ~rhs) ~rhs])
      `(compare [(get ~coll ~rhs) ~rhs] [(get ~coll ~lhs) ~lhs])))

; ref: https://clojuredocs.org/clojure.core/sorted-map-by#example-542692d5c026201cdc327094
(defn by-key-val [coll asc]
  (into (sorted-map-by (fn [lhs rhs] (key-val-cmp asc coll lhs rhs))) coll))

(defn solution
  "day1 solution"
  [asc]
  (let [occurrences
        (reduce line-reducer {} (split-lines (slurp data-file)))]
    (let [top-three (take 3 (by-key-val occurrences asc))]
      (reduce * 1 (reduce (fn [acc val] (conj acc (nth val 0))) [] top-three)))))

(defn day1-part1 [] (solution false))
(defn day1-part2 [] (solution false))

(defn -main
  "day1 solution"
  [& args]
  (println (day1-part2)))
