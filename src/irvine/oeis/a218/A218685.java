package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218685 O.g.f.: Sum_{n&gt;=0} (1+n^3*x)^n * x^n/n! * exp(-(1+n^3*x)*x).
 * @author Gregory Morse
 */
public class A218685 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218685() {
    super(0, 3, 1);
  }
}
