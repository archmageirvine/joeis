package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265509 a(n) = largest base-2 palindrome m &lt;= 2n+1 such that every base-2 digit of m is &lt;= the corresponding digit of 2n+1; m is written in base 10.
 * @author Gregory Morse
 */
public class A265509 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265509() {
    super(0, 2, 2, 1, false, true, false);
  }
}
