(ns advent-of-code-2026.day1-test
  (:require [clojure.test :refer :all]
            [clojure.java.io :as io]
            [advent-of-code-2026.day1 :refer [day1-part1 day1-part2 line-reducer]])
  (:import [java.util Base64]))

(def data-file (io/resource "day1.txt"))
(def example-data-file (io/resource "examples/day1.txt"))

(def part-2-answer
  (Integer/parseInt
   (String. (.decode (Base64/getDecoder) "NjIwMjU5MjA=") "UTF-8")))

(def part-1-answer
  (Integer/parseInt
   (String. (.decode (Base64/getDecoder) "MjI1NDQxMjE2") "UTF-8")))

(deftest line-reducer-test
  (testing "line-reducer callback"
    (is (= (reduce line-reducer {} ["1" "2" "1" "3"]) {1 2, 2 1, 3 1}))))

(deftest day1-part1-example-test
  (testing "day 1 part 1 example"
    (let [text-data (slurp example-data-file)]
      (is (= (day1-part1 text-data) 186276)))))

(deftest day1-part1-test
  (testing "day 1 part 1 solution"
    (let [text-data (slurp data-file)]
      (is (= (day1-part1 text-data) part-1-answer)))))

(deftest day1-part2-test
  (testing "day 1 part 2 solution"
    (let [text-data (slurp data-file)]
      (is (= (day1-part2 text-data) part-2-answer)))))
