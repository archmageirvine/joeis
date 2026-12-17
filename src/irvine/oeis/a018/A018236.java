package irvine.oeis.a018;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A018236 Weight distribution of hypothetical [ 72,36,16 ] doubly-even binary self-dual code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A018236 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A018236() {
    super(2, 72, 16, 4, 4, Mode.FULL);
  }
}
