package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265514 a(n) = largest base-4 palindrome m &lt;= n such that every base-4 digit of m is &lt;= the corresponding digit of n; m is written in base 4.
 * @author Gregory Morse
 */
public class A265514 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265514() {
    super(0, 4, 1, 0, false, true, true);
  }
}
