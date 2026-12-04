package irvine.oeis.a230;

import irvine.oeis.AdjacentPalindromePermutation;

/**
 * A230891 Working in base 2: a(0)=0, thereafter a(n+1) is the smallest number not already in the sequence such that the bits of a(n) and a(n+1) together can be rearranged to form a palindrome.
 * @author Gregory Morse
 */
public class A230891 extends AdjacentPalindromePermutation {

  /** Construct the sequence. */
  public A230891() {
    super(2, true);
  }
}
