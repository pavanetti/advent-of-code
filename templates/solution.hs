module Main where

import System.Environment (getArgs)

parse :: String -> [String]
parse = lines

part1 :: [String] -> Int
part1 = length

part2 :: [String] -> Int
part2 = length

main :: IO ()
main = do
  [part, fileName] <- getArgs
  input <- parse <$> readFile fileName
  print $ (if part == "1" then part1 else part2) input
