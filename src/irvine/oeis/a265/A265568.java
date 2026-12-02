package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265568 Smallest base-7 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265568 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265568() {
    super(0, 7, 1, 0, true, false, false);
  }
}
