package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218687 O.g.f.: Sum_{n&gt;=0} n^n * (1+n^3*x)^n * x^n/n! * exp(-n*(1+n^3*x)*x).
 * @author Gregory Morse
 */
public class A218687 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218687() {
    super(1, 3, 1);
  }
}
