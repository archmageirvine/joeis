package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265561 Smallest base-3 palindrome m &gt;= n, written in base 3.
 * @author Gregory Morse
 */
public class A265561 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265561() {
    super(0, 3, 1, 0, true, false, true);
  }
}
