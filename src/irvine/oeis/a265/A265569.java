package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265569 Smallest base-7 palindrome m &gt;= n, written in base 7.
 * @author Gregory Morse
 */
public class A265569 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265569() {
    super(0, 7, 1, 0, true, false, true);
  }
}
