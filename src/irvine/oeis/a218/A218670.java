package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218670 O.g.f.: Sum_{n&gt;=0} n^n * (1+n*x)^n * x^n/n! * exp(-n*x*(1+n*x)).
 * @author Gregory Morse
 */
public class A218670 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218670() {
    super(1, 1, 1);
  }
}
