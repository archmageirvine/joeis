package irvine.oeis.a112;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A112641 Weight distribution of quadratic residue code of length 23 over GF(3).
 * @author Georg Fischer
 */
public class A112641 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A112641() {
    super(3, 24, 9, 3, 1, Mode.PUNCTURE);
  }
}
