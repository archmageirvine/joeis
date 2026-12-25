package irvine.oeis.a222;

import irvine.oeis.gf.WeightedExponentialSum;

/**
 * A222053 O.g.f.: Sum_{n&gt;=0} (n^3*x)^n/(1-n^3*x)^n * exp(-n^3*x/(1-n^3*x)) / n!.
 * @author Gregory Morse
 */
public class A222053 extends WeightedExponentialSum {

  /** Construct the sequence. */
  public A222053() {
    super(3, 3, -1);
  }
}
