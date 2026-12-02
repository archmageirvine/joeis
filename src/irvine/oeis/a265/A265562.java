package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265562 Smallest base-4 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265562 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265562() {
    super(0, 4, 1, 0, true, false, false);
  }
}
