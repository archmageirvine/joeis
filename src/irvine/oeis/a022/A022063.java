package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022063 Theta series of D_32 lattice.
 * @author Sean A. Irvine
 */
public class A022063 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022063() {
    super(32, SeriesType.POWER, 2);
  }
}
