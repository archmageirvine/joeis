package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231930 Greedy permutation pairing the base-8 digits of consecutive terms into a proper palindrome, written in base 8.
 * @author Gregory Morse
 */
public class A231930 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231930() {
    super(8, true);
  }
}
