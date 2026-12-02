package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265564 Smallest base-5 palindrome m &gt;= n, written in base 10.
 * @author Gregory Morse
 */
public class A265564 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265564() {
    super(0, 5, 1, 0, true, false, false);
  }
}
