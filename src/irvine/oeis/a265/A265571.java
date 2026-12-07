package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265571 Smallest base-8 palindrome m &gt;= n, written in base 8.
 * @author Gregory Morse
 */
public class A265571 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265571() {
    super(0, 8, 1, 0, true, false, true);
  }
}
