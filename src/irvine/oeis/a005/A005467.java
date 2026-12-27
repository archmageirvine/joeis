package irvine.oeis.a005;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003439;

/**
 * A005467 6 X 6 stochastic matrices of integers.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A005467 extends FiniteSequence {

  /** Construct the sequence. */
  public A005467() {
    super(0, FINITE, A005466.coefficients(6, new A003439()));
  }
}
