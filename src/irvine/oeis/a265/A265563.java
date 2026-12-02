package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265563 Smallest base-4 palindrome m &gt;= n, written in base 4.
 * @author Gregory Morse
 */
public class A265563 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265563() {
    super(0, 4, 1, 0, true, false, true);
  }
}
