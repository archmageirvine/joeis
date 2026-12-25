package irvine.oeis.a218;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A218668 O.g.f.: Sum_{n&gt;=0} 1/(1-n^2*x)^n * x^n/n! * exp(-x/(1-n^2*x)).
 * @author Gregory Morse
 */
public class A218668 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A218668() {
    super(0, 2, -1);
  }
}
