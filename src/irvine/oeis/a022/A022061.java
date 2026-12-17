package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022061 Theta series of D_30 lattice.
 * @author Sean A. Irvine
 */
public class A022061 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022061() {
    super(30, SeriesType.POWER, 2);
  }
}
