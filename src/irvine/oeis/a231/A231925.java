package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231925 Greedy permutation pairing the base-5 digits of consecutive terms into a proper palindrome.
 * @author Gregory Morse
 */
public class A231925 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231925() {
    super(5, false);
  }
}
