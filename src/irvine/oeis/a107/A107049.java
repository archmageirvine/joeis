package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107049 Numerators of coefficients that satisfy: 3^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = a(k)/A107050(k).
 * @author Gregory Morse
 */
public class A107049 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107049() {
    super(3, false);
  }
}
