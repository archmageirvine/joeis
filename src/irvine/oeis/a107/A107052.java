package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107052 Denominators of coefficients that satisfy: 4^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = A107051(k)/a(k).
 * @author Gregory Morse
 */
public class A107052 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107052() {
    super(4, true);
  }
}
