package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107048 Denominators of coefficients that satisfy: 2^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = A107047(k)/a(k).
 * @author Gregory Morse
 */
public class A107048 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107048() {
    super(2, true);
  }
}
