package irvine.oeis.a107;

import irvine.oeis.recur.PowerEvaluationCoefficients;

/**
 * A107053 Numerators of coefficients that satisfy: 5^n = Sum_{k=0..n} c(k)*x^k for n&gt;=0, where c(k) = a(k)/A107054(k).
 * @author Gregory Morse
 */
public class A107053 extends PowerEvaluationCoefficients {

  /** Construct the sequence. */
  public A107053() {
    super(5, false);
  }
}
