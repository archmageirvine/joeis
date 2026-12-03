package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231920 Greedy permutation pairing the base-3 digits of consecutive terms into a proper palindrome, written in base 3.
 * @author Gregory Morse
 */
public class A231920 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231920() {
    super(3, true);
  }
}
