package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231922 Greedy permutation pairing the base-4 digits of consecutive terms into a proper palindrome, written in base 4.
 * @author Gregory Morse
 */
public class A231922 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231922() {
    super(4, true);
  }
}
