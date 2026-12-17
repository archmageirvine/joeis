package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022058 Theta series of D_27 lattice.
 * @author Sean A. Irvine
 */
public class A022058 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022058() {
    super(27, SeriesType.POWER, 2);
  }
}
