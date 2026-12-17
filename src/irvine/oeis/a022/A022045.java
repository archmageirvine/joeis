package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022045 Theta series of D_14 lattice.
 * @author Sean A. Irvine
 */
public class A022045 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022045() {
    super(14, SeriesType.POWER, 2);
  }
}
