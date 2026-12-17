package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022050 Theta series of D_19 lattice.
 * @author Sean A. Irvine
 */
public class A022050 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022050() {
    super(19, SeriesType.POWER, 2);
  }
}
