package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218679 O.g.f.: Sum_{n&gt;=0} n^n * (1+n*x)^(4*n) * x^n/n! * exp(-n*x*(1+n*x)^4).
 * @author Gregory Morse
 */
public class A218679 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218679() {
    super(1, 1, 4);
  }
}
