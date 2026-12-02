package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265542 Largest base-9 palindrome m &lt;= n, written in base 9.
 * @author Gregory Morse
 */
public class A265542 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265542() {
    super(0, 9, 1, 0, false, false, true);
  }
}
