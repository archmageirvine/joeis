package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218677 O.g.f.: Sum_{n&gt;=0} n^n * (1+n*x)^(2*n) * x^n/n! * exp(-n*x*(1+n*x)^2).
 * @author Gregory Morse
 */
public class A218677 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218677() {
    super(1, 1, 2);
  }
}
