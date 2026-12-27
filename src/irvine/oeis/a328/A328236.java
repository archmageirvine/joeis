package irvine.oeis.a328;

import irvine.oeis.transform.ArithmeticDerivativeDivisibility;

/**
 * A328236 The least m &gt; 1 such that the arithmetic derivative of m*n is a multiple of the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A328236 extends ArithmeticDerivativeDivisibility {

  /** Construct the sequence. */
  public A328236() {
    super(true, false);
  }
}
