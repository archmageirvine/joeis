package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265559 Smallest base-2 palindrome m &gt;= n, written in base 2.
 * @author Gregory Morse
 */
public class A265559 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265559() {
    super(0, 2, 1, 0, true, false, true);
  }
}
