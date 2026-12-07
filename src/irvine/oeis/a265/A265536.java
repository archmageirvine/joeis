package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265536 Largest base-6 palindrome m &lt;= n, written in base 6.
 * @author Gregory Morse
 */
public class A265536 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265536() {
    super(0, 6, 1, 0, false, false, true);
  }
}
