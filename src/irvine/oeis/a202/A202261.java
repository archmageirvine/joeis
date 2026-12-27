package irvine.oeis.a202;

import irvine.oeis.a185.A185282;
import irvine.oeis.triangle.DirectArrayColumnSequence;

/**
 * A202261 Number of n-element subsets that can be chosen from {1,2,...,2*n} having element sum n^2.
 * @author Gregory Morse
 */
public class A202261 extends DirectArrayColumnSequence {

  /** Construct the sequence. */
  public A202261() {
    super(0, new A185282(), 1);
  }
}
