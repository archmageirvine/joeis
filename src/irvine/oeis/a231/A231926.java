package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231926 Greedy permutation pairing the base-6 digits of consecutive terms into a proper palindrome, written in base 6.
 * @author Gregory Morse
 */
public class A231926 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231926() {
    super(6, true);
  }
}
