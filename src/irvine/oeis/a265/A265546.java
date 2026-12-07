package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265546 a(n) = smallest base-4 palindrome m &gt;= n such that every base-4 digit of n is &lt;= the corresponding base-4 digit of m; m is written in base 10.
 * @author Gregory Morse
 */
public class A265546 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265546() {
    super(0, 4, 1, 0, true, true, false);
  }
}
