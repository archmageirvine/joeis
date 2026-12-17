package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022073 Theta series of D*_20 lattice.
 * @author Sean A. Irvine
 */
public class A022073 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022073() {
    super(20, SeriesType.DUAL, 4);
  }
}
