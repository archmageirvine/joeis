package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107054 Denominators of coefficients that satisfy: 5^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = A107053(k)/a(k).
 * @author Gregory Morse
 */
public class A107054 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107054() {
    super(5, true);
  }
}
