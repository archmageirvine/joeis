package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022051 Theta series of D_20 lattice.
 * @author Sean A. Irvine
 */
public class A022051 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022051() {
    super(20, SeriesType.POWER, 2);
  }
}
