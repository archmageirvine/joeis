package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022070 Theta series of D*_17 lattice.
 * @author Sean A. Irvine
 */
public class A022070 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022070() {
    super(17, SeriesType.DUAL, 1);
  }
}
