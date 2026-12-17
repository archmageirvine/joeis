package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022049 Theta series of D_18 lattice.
 * @author Sean A. Irvine
 */
public class A022049 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022049() {
    super(18, SeriesType.POWER, 2);
  }
}
