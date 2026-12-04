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

; ref: https://clojuredocs.org/clojure.core/sorted-map-by#example-542692d5c026201cdc327094
(defn by-key-val [coll]
  (into (sorted-map-by (fn [key1 key2]
                         (compare [(get coll key2) key2]
                                  [(get coll key1) key1]))) coll))

(defn -main
  "day1 solution"
  [& args]
  (let [occurrences
        (reduce line-reducer (hash-map) (split-lines (slurp data-file)))]
    (let [top-three (take 3 (by-key-val occurrences))]
      (println (reduce * 1 (reduce (fn [acc val] (conj acc (nth val 0))) [] top-three))))))
