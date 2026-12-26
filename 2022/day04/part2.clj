(ns part2
  (:require [part1 :refer [find-answer]]))

(defn overlaps?
  [[lower-a upper-a]
   [lower-b upper-b]]
  (and
    (<= lower-a upper-b)
    (<= lower-b upper-a)))

(defn -main
  [& args]
  (println
    (find-answer overlaps? args)))
