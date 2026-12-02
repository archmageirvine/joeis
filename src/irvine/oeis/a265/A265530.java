package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265530 Largest base-3 palindrome m &lt;= n, written in base 3.
 * @author Gregory Morse
 */
public class A265530 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265530() {
    super(0, 3, 1, 0, false, false, true);
  }
}
