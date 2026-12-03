package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231923 Greedy permutation pairing the base-4 digits of consecutive terms into a proper palindrome.
 * @author Gregory Morse
 */
public class A231923 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231923() {
    super(4, false);
  }
}
