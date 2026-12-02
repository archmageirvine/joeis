package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265570 Smallest base-8 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265570 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265570() {
    super(0, 8, 1, 0, true, false, false);
  }
}
