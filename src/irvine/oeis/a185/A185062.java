package irvine.oeis.a185;

import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A185062 Number of n-element subsets that can be chosen from {1,2,...,2*n^3} having element sum n^4.
 * @author Gregory Morse
 */
public class A185062 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A185062() {
    super(0, new A185282(), 3);
  }
}
