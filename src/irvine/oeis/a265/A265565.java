package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265565 Smallest base-5 palindrome m &gt;= n, written in base 5.
 * @author Gregory Morse
 */
public class A265565 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265565() {
    super(0, 5, 1, 0, true, false, true);
  }
}
