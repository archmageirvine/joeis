package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022054 Theta series of D_23 lattice.
 * @author Sean A. Irvine
 */
public class A022054 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022054() {
    super(23, SeriesType.POWER, 2);
  }
}
