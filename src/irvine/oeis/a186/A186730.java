package irvine.oeis.a186;

import irvine.oeis.a185.A185282;
import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A186730 Number of n-element subsets that can be chosen from {1,2,...,2*n^2} having element sum n^3.
 * @author Gregory Morse
 */
public class A186730 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A186730() {
    super(0, new A185282(), 2);
  }
}
