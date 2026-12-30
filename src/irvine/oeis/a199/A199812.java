package irvine.oeis.a199;

import irvine.oeis.a255.A255170;

/**
 * A199812 Number of distinct values taken by w^w^...^w (with n w's and parentheses inserted in all possible ways) where w is the first transfinite ordinal omega.
 * @author Gregory Morse
 */
public class A199812 extends A255170 {

  // Every value is omega^(omega^e). Combining two values replaces
  // e by e + omega^f, where f comes from the right subtree. In Cantor
  // normal form the surviving f's are nonincreasing: an unordered rooted
  // tree with one node per surviving omega. Any non-star tree can be
  // padded to any larger size by inserting leaves before a non-leaf
  // child, since 1 + omega^f = omega^f for f > 0. A star cannot be
  // padded, so count trees of size at most n except the n-1 smaller stars.
}
