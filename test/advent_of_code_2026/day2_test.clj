(ns advent-of-code-2026.day2-test
  (:require [clojure.test :refer :all]
            [clojure.java.io :as io]
            [advent-of-code-2026.day2 :refer [solution]]))

(def data-file (io/resource "day2.txt"))

(deftest day2-part1-example-1-test
  (testing "day 2 part 1 example 1"
    (is (= (solution "obbvb") 16))))

(deftest day2-part1-example-2-test
  (testing "day 2 part 1 example 2"
    (is (= (solution "roygbv") 11))))

(deftest day2-part1-example-3-test
  (testing "day 2 part 1 example 3"
    (is (= (solution "vbgyor") 30))))

(deftest day2-part1-example-4-test
  (testing "day 2 part 1 example 4"
    (is (= (solution "vvvvvv") 35))))
