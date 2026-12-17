package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022043 Theta series of D_12 lattice.
 * @author Sean A. Irvine
 */
public class A022043 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022043() {
    super(12, SeriesType.POWER, 2);
  }
}
