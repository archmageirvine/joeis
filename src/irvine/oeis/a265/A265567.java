package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265567 Smallest base-6 palindrome m &gt;= n, written in base 6.
 * @author Gregory Morse
 */
public class A265567 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265567() {
    super(0, 6, 1, 0, true, false, true);
  }
}
