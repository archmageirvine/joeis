package irvine.oeis.a030;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A030331 Weight distribution of hypothetical [ 24,12,10 ] trace-self-dual additive code over GF(4).
 * @author Georg Fischer
 */
public class A030331 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A030331() {
    super(4, 24, 10, 2, 2, Mode.FULL);
  }
}
