package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022057 Theta series of D_26 lattice.
 * @author Sean A. Irvine
 */
public class A022057 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022057() {
    super(26, SeriesType.POWER, 2);
  }
}
