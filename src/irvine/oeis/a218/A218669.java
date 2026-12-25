package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218669 O.g.f.: Sum_{n&gt;=0} 1/(1-n^3*x)^n * x^n/n! * exp(-x/(1-n^3*x)).
 * @author Gregory Morse
 */
public class A218669 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218669() {
    super(0, 3, -1);
  }
}
