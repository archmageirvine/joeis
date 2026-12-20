package irvine.oeis.a036;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A036279 Denominators in the Taylor series for tan(x).
 * @author Sean A. Irvine
 */
public class A036279 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A036279() {
    super(1, 2, "x*tan(x)");
  }
}
