package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265525 a(n) = largest base-10 palindrome m &lt;= n such that every base-10 digit of m is &lt;= the corresponding digit of n.
 * @author Gregory Morse
 */
public class A265525 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265525() {
    super(0, 10, 1, 0, false, true, false);
  }
}
