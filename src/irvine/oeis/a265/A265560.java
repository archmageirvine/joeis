package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265560 Smallest base-3 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265560 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265560() {
    super(0, 3, 1, 0, true, false, false);
  }
}
