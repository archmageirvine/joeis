package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265572 Smallest base-9 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265572 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265572() {
    super(0, 9, 1, 0, true, false, false);
  }
}
