package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265513 a(n) = largest base-4 palindrome m &lt;= n such that every base-4 digit of m is &lt;= the corresponding digit of n; m is written in base 10.
 * @author Gregory Morse
 */
public class A265513 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265513() {
    super(0, 4, 1, 0, false, true, false);
  }
}
