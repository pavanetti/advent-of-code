(ns part2
  (:require [clojure.set :as set]
            [aoc.utils :refer [file-name-from-args]]
            [part1 :refer [item-priority rucksacks-from-file]]))

(defn group-badge
  [group-sacks]
  (first
    (apply set/intersection
      (map set group-sacks))))

(defn groups-from-rucksacks
  [rucksacks]
  (partition 3 rucksacks))

(defn priority-sum-of-groups-badges
  [rucksacks]
  (let [groups (groups-from-rucksacks rucksacks)
        badges (map group-badge groups)
        priorities (map item-priority badges)]
    (apply + priorities)))

(defn find-answer
  [args]
  (priority-sum-of-groups-badges
    (rucksacks-from-file
      (file-name-from-args args
        :default "../../puzzles/2022/03/input.txt"))))

(defn -main
  [& args]
  (println (find-answer args)))
