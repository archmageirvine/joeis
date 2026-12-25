package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218680 O.g.f.: A(x) = Sum_{n&gt;=0} n^n*x^n/(1-n*x)^(2*n)/n! * exp(-n*x/(1-n*x)^2).
 * @author Gregory Morse
 */
public class A218680 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218680() {
    super(1, 1, -2);
  }
}
