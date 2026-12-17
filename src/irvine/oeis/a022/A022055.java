package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022055 Theta series of D_24 lattice.
 * @author Sean A. Irvine
 */
public class A022055 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022055() {
    super(24, SeriesType.POWER, 2);
  }
}
