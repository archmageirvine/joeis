package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265540 Largest base-8 palindrome m &lt;= n, written in base 8.
 * @author Gregory Morse
 */
public class A265540 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265540() {
    super(0, 8, 1, 0, false, false, true);
  }
}
