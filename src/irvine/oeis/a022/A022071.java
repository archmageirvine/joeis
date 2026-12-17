package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022071 Theta series of D*_18 lattice.
 * @author Sean A. Irvine
 */
public class A022071 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022071() {
    super(18, SeriesType.DUAL, 2);
  }
}
