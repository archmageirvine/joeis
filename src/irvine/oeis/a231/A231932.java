package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231932 Working in base 9: a(0)=0, thereafter a(n+1) is the smallest number not already in the sequence such that the bits of a(n) and a(n+1) together can be rearranged to form a palindrome.
 * @author Gregory Morse
 */
public class A231932 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231932() {
    super(9, true);
  }
}
