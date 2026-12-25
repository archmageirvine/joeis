package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107047 Numerators of coefficients that satisfy: 2^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = a(k)/A107048(k).
 * @author Gregory Morse
 */
public class A107047 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107047() {
    super(2, false);
  }
}
