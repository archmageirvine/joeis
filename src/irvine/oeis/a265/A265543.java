package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265543 a(n) = smallest base-2 palindrome m &gt;= n such that every base-2 digit of n is &lt;= the corresponding digit of m; m is written in base 2.
 * @author Gregory Morse
 */
public class A265543 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265543() {
    super(0, 2, 1, 0, true, true, true);
  }
}
