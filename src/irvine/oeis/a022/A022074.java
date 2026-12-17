package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022074 Theta series of D*_21 lattice.
 * @author Sean A. Irvine
 */
public class A022074 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022074() {
    super(21, SeriesType.DUAL, 1);
  }
}
