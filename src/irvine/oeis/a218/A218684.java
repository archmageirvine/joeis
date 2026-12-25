package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218684 O.g.f.: Sum_{n&gt;=0} (1+n^2*x)^n * x^n/n! * exp(-(1+n^2*x)*x).
 * @author Gregory Morse
 */
public class A218684 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218684() {
    super(0, 2, 1);
  }
}
