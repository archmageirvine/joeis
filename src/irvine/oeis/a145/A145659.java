package irvine.oeis.a145;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A145659 Weight distribution of [80,40,16] binary extended quadratic-residue (or QR) code.
 * @author Georg Fischer, Gregory Morse
 */
public class A145659 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A145659() {
    super(2, 80, 16, 4, 4, Mode.FULL);
  }
}
