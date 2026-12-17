package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022048 Theta series of D_17 lattice.
 * @author Sean A. Irvine
 */
public class A022048 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022048() {
    super(17, SeriesType.POWER, 2);
  }
}
