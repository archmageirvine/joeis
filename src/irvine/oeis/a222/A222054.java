package irvine.oeis.a222;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A222054 O.g.f.: Sum_{n&gt;=0} (n^4*x)^n/(1-n^4*x)^n * exp(-n^4*x/(1-n^4*x)) / n!.
 * @author Gregory Morse
 */
public class A222054 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A222054() {
    super(4, 4, -1);
  }
}
