(ns com.github.wsgtcyx.destiny-matrix.energy-test
  (:require [clojure.test :refer [deftest is testing]]
            [com.github.wsgtcyx.destiny-matrix.energy :as dm]))

(deftest calculates-sample-date
  (testing "1990-12-31 matches the ported logic snapshot"
    (let [result (dm/calculate "1990-12-31")]
      (is (= {:apoint 4 :bpoint 12 :cpoint 19} (:base result)))
      (is (= 8 (get-in result [:points :dpoint])))
      (is (= 7 (get-in result [:points :epoint])))
      (is (= 5 (get-in result [:points :upoint])))
      (is (= 12 (get-in result [:purposes :generalpurpose])))
      (is (= 17 (get-in result [:purposes :planetarypurpose])))
      (is (= 17 (get-in result [:chart-heart :resultphysics])))
      (is (= 12 (get-in result [:chart-heart :resultenergy])))
      (is (= 11 (get-in result [:chart-heart :resultemotions])))
      (is (= 20 (get-in result [:years :afpoint])))
      (is (= 6 (get-in result [:years :af1point])))
      (is (= 10 (get-in result [:years :fbpoint]))))))

(deftest supports-map-input-and-skip-validation
  (testing "map input + validate false"
    (is (= (dm/calculate "1990-12-31")
           (dm/calculate {:year 1990 :month 12 :day 31})))
    (is (= (dm/calculate {:year 1990 :month 12 :day 31})
           (dm/calculate {:y 1990 :m 12 :d 31})))
    (is (thrown? clojure.lang.ExceptionInfo
                 (dm/calculate {:year 2024 :month 2 :day 30})))
    (is (map? (dm/calculate {:year 2024 :month 2 :day 30} {:validate false})))))
