package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022083 Theta series of D*_30 lattice.
 * @author Sean A. Irvine
 */
public class A022083 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022083() {
    super(30, SeriesType.DUAL, 2);
  }
}
