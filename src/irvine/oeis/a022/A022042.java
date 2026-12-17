package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022042 Theta series of D_11 lattice.
 * @author Sean A. Irvine
 */
public class A022042 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022042() {
    super(11, SeriesType.POWER, 2);
  }
}
