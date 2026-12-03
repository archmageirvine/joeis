package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231924 Greedy permutation pairing the base-5 digits of consecutive terms into a proper palindrome, written in base 5.
 * @author Gregory Morse
 */
public class A231924 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231924() {
    super(5, true);
  }
}
