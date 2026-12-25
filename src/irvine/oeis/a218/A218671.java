package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218671 O.g.f.: Sum_{n&gt;=0} n^(2*n) * (1+n*x)^n * x^n/n! * exp(-n^2*x*(1+n*x)).
 * @author Gregory Morse
 */
public class A218671 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218671() {
    super(2, 1, 1);
  }
}
