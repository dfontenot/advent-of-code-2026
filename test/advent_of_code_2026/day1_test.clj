(ns advent-of-code-2026.day1-test
  (:require [clojure.test :refer :all]
            [advent-of-code-2026.day1 :refer :all]))

(deftest line-reducer-test
  (testing "line-reducer callback"
    (is (= (reduce line-reducer {} ["1" "2" "1" "3"]) {1 2, 2 1, 3, 1}))))
