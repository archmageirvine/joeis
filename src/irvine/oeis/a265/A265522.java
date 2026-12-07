package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265522 a(n) = largest base-8 palindrome m &lt;= n such that every base-8 digit of m is &lt;= the corresponding digit of n; m is written in base 8.
 * @author Gregory Morse
 */
public class A265522 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265522() {
    super(0, 8, 1, 0, false, true, true);
  }
}
