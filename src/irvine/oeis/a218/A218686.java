package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218686 O.g.f.: Sum_{n&gt;=0} n^n * (1+n^2*x)^n * x^n/n! * exp(-n*(1+n^2*x)*x).
 * @author Gregory Morse
 */
public class A218686 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218686() {
    super(1, 2, 1);
  }
}
