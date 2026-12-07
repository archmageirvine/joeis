package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265528 Largest base-2 palindrome m &lt;= 2n, written in base 2.
 * @author Gregory Morse
 */
public class A265528 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265528() {
    super(0, 2, 2, 0, false, false, true);
  }
}
