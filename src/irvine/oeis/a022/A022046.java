package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022046 Theta series of D_15 lattice.
 * @author Sean A. Irvine
 */
public class A022046 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022046() {
    super(15, SeriesType.POWER, 2);
  }
}
