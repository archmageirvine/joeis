package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022062 Theta series of D_31 lattice.
 * @author Sean A. Irvine
 */
public class A022062 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022062() {
    super(31, SeriesType.POWER, 2);
  }
}
