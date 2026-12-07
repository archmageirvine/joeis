package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265510 a(n) = largest base-2 palindrome m &lt;= 2n+1 such that every base-2 digit of m is &lt;= the corresponding digit of 2n+1; m is written in base 2.
 * @author Gregory Morse
 */
public class A265510 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265510() {
    super(0, 2, 2, 1, false, true, true);
  }
}
