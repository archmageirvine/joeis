package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022056 Theta series of D_25 lattice.
 * @author Sean A. Irvine
 */
public class A022056 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022056() {
    super(25, SeriesType.POWER, 2);
  }
}
