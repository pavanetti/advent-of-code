(ns solution
  (:require [aoc.utils :refer [process-file]]))

(defn parse-line
  [line]
  line)

(defn part1
  [input]
  nil)

(defn part2
  [input]
  nil)

(defn -main
  [part file-name]
  (let [solve (case part "1" part1, "2" part2)]
    (println (solve (process-file file-name parse-line)))))
