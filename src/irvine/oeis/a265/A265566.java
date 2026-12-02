package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265566 Smallest base-6 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265566 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265566() {
    super(0, 6, 1, 0, true, false, false);
  }
}
