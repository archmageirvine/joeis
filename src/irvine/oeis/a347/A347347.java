package irvine.oeis.a347;

import irvine.oeis.base.PalindromicSuffix;

/**
 * A347347 If n is odd, a(n) is the smallest positive integer that is a palindrome when represented in binary, and is made by appending some number (zero or more) of binary digits on the left of n's binary representation. If n is even, then a(n) = 0.
 * @author Gregory Morse
 */
public class A347347 extends PalindromicSuffix {

  /** Construct the sequence. */
  public A347347() {
    super(2);
  }
}
