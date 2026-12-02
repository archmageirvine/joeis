package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265523 a(n) = largest base-9 palindrome m &lt;= n such that every base-9 digit of m is &lt;= the corresponding digit of n; m is written in base 10.
 * @author Gregory Morse
 */
public class A265523 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265523() {
    super(0, 9, 1, 0, false, true, false);
  }
}
