package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218678 O.g.f.: Sum_{n&gt;=0} n^n * (1+n*x)^(3*n) * x^n/n! * exp(-n*x*(1+n*x)^3).
 * @author Gregory Morse
 */
public class A218678 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218678() {
    super(1, 1, 3);
  }
}
