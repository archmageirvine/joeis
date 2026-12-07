package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265526 Largest base-2 palindrome m &lt;= n, written in base 2.
 * @author Gregory Morse
 */
public class A265526 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265526() {
    super(0, 2, 1, 0, false, false, true);
  }
}
