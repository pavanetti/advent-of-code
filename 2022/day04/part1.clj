(ns part1
  (:require [clojure.string :as string]
            [aoc.utils :refer [process-file file-name-from-args int-from-string]]))

(defn range-contains?
  [[lower-a upper-a]
   [lower-b upper-b]]
  (and
    (<= lower-a lower-b)
    (>= upper-a upper-b)))

(defn one-contains-other?
  [range-a range-b]
  (or
    (range-contains? range-a range-b)
    (range-contains? range-b range-a)))

(defn pairs-count-by
  [predicate range-pairs]
  (count
    (filter
      (partial apply predicate)
      range-pairs)))

(defn ranges-from-line
  [line]
  (let [[a b] (string/split line #",")
        [lower-a upper-a] (string/split a #"-")
        [lower-b upper-b] (string/split b #"-")]
    [(map int-from-string [lower-a upper-a])
     (map int-from-string [lower-b upper-b])]))

(defn ranges-from-file
  [file-name]
  (process-file file-name ranges-from-line))

(defn count-from-file-by
  [predicate file-name]
  (pairs-count-by predicate
    (ranges-from-file file-name)))

(defn find-answer
  [predicate args]
  (count-from-file-by predicate
    (file-name-from-args args
      :default "../../puzzles/2022/04/input.txt")))

(defn -main
  [& args]
  (println
    (find-answer one-contains-other? args)))
