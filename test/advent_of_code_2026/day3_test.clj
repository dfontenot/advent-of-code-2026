(ns advent-of-code-2026.day3-test
  (:require [advent-of-code-2026.day3 :refer [as-graph-nodes node-pos]]
            [clojure.java.io :as io]
            [clojure.test :refer :all])
  (:import [java.util Base64]))

(def data-file (io/resource "day3.txt"))

; TODO: loop over these examples, or macro this
(def part1-example-1 (io/resource "examples/day3_1.txt"))
(def part1-example-2 (io/resource "examples/day3_2.txt"))
(def part1-example-3 (io/resource "examples/day3_3.txt"))
(def part1-example-4 (io/resource "examples/day3_4.txt"))
(def part1-example-5 (io/resource "examples/day3_5.txt"))
(def part1-example-6 (io/resource "examples/day3_6.txt"))
(def part1-example-7 (io/resource "examples/day3_7.txt"))
(def part1-example-8 (io/resource "examples/day3_8.txt"))
(def part1-example-9 (io/resource "examples/day3_9.txt"))
(def part1-example-10 (io/resource "examples/day3_10.txt"))

(def part-1-answer
  (Integer/parseInt
   (String. (.decode (Base64/getDecoder) "Mzk2OQ==") "UTF-8")))

(def part-2-answer
  (Integer/parseInt
   (String. (.decode (Base64/getDecoder) "NjQ2Mw==") "UTF-8")))

(deftest graph-dims-test
  (testing "has correct dims"
    (let [graph (as-graph-nodes (slurp part1-example-1))]
      (is (= (count (get graph :nodes)) 4))
      (is (= (get graph :width) 5))
      (is (= (get graph :height) 5)))))

(deftest node-pos-test
  (testing "node pos extraction"
    (is (= (node-pos :1-2) {:row 1 :col 2}))))

(deftest nodes-test
  (testing "correctly imported node locations"
    (let [graph (as-graph-nodes (slurp part1-example-3))]
      (is (= (get graph :nodes) #{:2-1 :2-2 :3-1 :3-2})))))

; TODO: map filename -> expected count
(deftest day3-part1-examples-test
  (testing "day 3 part 1 examples"
    (is (= as-graph-nodes (slurp part1-example-1) 1))
    (is (= as-graph-nodes (slurp part1-example-2) 1))
    (is (= as-graph-nodes (slurp part1-example-3) 1))
    (is (= as-graph-nodes (slurp part1-example-4) 1))
    (is (= as-graph-nodes (slurp part1-example-5) 2))
    (is (= as-graph-nodes (slurp part1-example-6) 2))
    (is (= as-graph-nodes (slurp part1-example-7) 2))
    (is (= as-graph-nodes (slurp part1-example-8) 2))
    (is (= as-graph-nodes (slurp part1-example-9) 5))
    (is (= as-graph-nodes (slurp part1-example-10) 30))))

; (deftest day3-part1-test
;   (testing "day 3 part 1 solution"
;     (let [text-data (slurp data-file)]
;       (is (= (solution text-data) part-1-answer)))))
