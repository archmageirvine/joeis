package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107051 Numerators of coefficients that satisfy: 4^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = a(k)/A107052(k).
 * @author Gregory Morse
 */
public class A107051 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107051() {
    super(4, false);
  }
}
