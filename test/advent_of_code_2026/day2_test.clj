(ns advent-of-code-2026.day2-test
  (:require [advent-of-code-2026.day2 :refer [decrement-or-evict letters
                                              part-a-solution rewrite
                                              waypoint-dist]]
            [clojure.java.io :as io]
            [clojure.test :refer :all])
  (:import [java.util Base64]))

(def data-file (io/resource "day2.txt"))

(def part-1-answer
  (Integer/parseInt
   (String. (.decode (Base64/getDecoder) "Mzk2OQ==") "UTF-8")))

(def part-2-answer
  (Integer/parseInt
   (String. (.decode (Base64/getDecoder) "NjQ2Mw==") "UTF-8")))

(deftest day2-part1-examples-test
  (testing "day 2 part 1 examples"
    (is (= (part-a-solution "obbvb") 16))
    (is (= (part-a-solution "roygbv") 11))
    (is (= (part-a-solution "vbgyor") 30))
    (is (= (part-a-solution "vvvvvv") 35))))

(deftest day2-part1-test
  (testing "day 2 part 1 solution"
    (let [text-data (slurp data-file)]
      (is (= (part-a-solution text-data) part-1-answer)))))

(deftest waypoint-dist-test
  (testing "waypoint distances"
    ; NOTE: not exhaustive
    (is (= (waypoint-dist "r" "r") 6))
    (is (= (waypoint-dist \r \r) 6))
    (is (= (waypoint-dist "r" "o") 1))
    (is (= (waypoint-dist "o" "y") 1))
    (is (= (waypoint-dist \o "y") 1))
    (is (= (waypoint-dist "g" "y") 5))
    (is (= (waypoint-dist "g" \y) 5))
    (is (= (waypoint-dist "r" "v") 5))
    (is (= (waypoint-dist "g" "o") 4))))

(deftest decrement-or-evict-test
  (testing "decrement or evict from hashmap"
    (is (= (decrement-or-evict {"a" 1 "b" 2} "a") {"b" 2}))
    (is (= (decrement-or-evict {:a 1 :b 2} :a) {:b 2}))
    (is (= (decrement-or-evict {"a" 1 "b" 2} "b") {"a" 1 "b" 1}))))

(deftest rewrite-test
  (testing "rewriting programs test"
    (is (= (rewrite "rybryb") "rrbbyy"))
    (is (= (rewrite "vrvbvg") "rvvvbg"))))

(deftest day2-part2-examples-test
  (testing "day 2 part 2 examples"
    (is (= (part-a-solution (rewrite "groovyyoyo")) 55))
    (is (= (part-a-solution (rewrite "roygbvroygbvroygbv")) 103))))

(deftest day2-part2-test
  (testing "day 2 part 2 solution"
    (let [text-data (slurp data-file)]
      (is (= (part-a-solution (rewrite (letters text-data))) part-2-answer)))))
