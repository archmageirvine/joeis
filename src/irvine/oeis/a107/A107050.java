package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107050 Denominators of coefficients that satisfy: 3^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = A107049(k)/a(k).
 * @author Gregory Morse
 */
public class A107050 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107050() {
    super(3, true);
  }
}
