package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022053 Theta series of D_22 lattice.
 * @author Sean A. Irvine
 */
public class A022053 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022053() {
    super(22, SeriesType.POWER, 2);
  }
}
