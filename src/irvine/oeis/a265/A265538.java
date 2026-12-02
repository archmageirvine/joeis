package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265538 Largest base-7 palindrome m &lt;= n, written in base 7.
 * @author Gregory Morse
 */
public class A265538 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265538() {
    super(0, 7, 1, 0, false, false, true);
  }
}
