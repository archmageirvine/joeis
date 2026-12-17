package irvine.oeis.a001;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A001382 Weight distribution of ternary [ 24,12,9 ] quadratic residue code (also of Pless symmetry code).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A001382 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A001382() {
    super(3, 24, 9, 3, 3, Mode.FULL);
  }
}
