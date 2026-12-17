package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022052 Theta series of D_21 lattice.
 * @author Sean A. Irvine
 */
public class A022052 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022052() {
    super(21, SeriesType.POWER, 2);
  }
}
