package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265548 a(n) = smallest base-5 palindrome m &gt;= n such that every base-5 digit of n is &lt;= the corresponding digit of m; m is written in base 10.
 * @author Gregory Morse
 */
public class A265548 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265548() {
    super(0, 5, 1, 0, true, true, false);
  }
}
