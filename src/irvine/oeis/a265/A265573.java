package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265573 Smallest base-9 palindrome m &gt;= n, written in base 9.
 * @author Gregory Morse
 */
public class A265573 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265573() {
    super(0, 9, 1, 0, true, false, true);
  }
}
