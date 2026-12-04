package irvine.oeis.a231;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A231926 Working in base 6: a(0)=0, thereafter a(n+1) is the smallest number not already in the sequence such that the bits of a(n) and a(n+1) together can be rearranged to form a palindrome.
 * @author Gregory Morse
 */
public class A231926 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A231926() {
    super(6, true);
  }
}
