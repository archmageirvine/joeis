package irvine.oeis.a028;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A028299 Weight distribution of the dodecacode, a [[12,0,6]] quantum-error-correcting code.
 * @author Georg Fischer
 */
public class A028299 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A028299() {
    super(4, 12, 6, 2, 2, Mode.FULL);
  }
}
