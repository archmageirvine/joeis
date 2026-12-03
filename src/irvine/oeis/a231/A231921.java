package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231921 Greedy permutation pairing the base-3 digits of consecutive terms into a proper palindrome.
 * @author Gregory Morse
 */
public class A231921 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231921() {
    super(3, false);
  }
}
