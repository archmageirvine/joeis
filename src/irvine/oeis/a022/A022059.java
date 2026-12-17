package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022059 Theta series of D_28 lattice.
 * @author Sean A. Irvine
 */
public class A022059 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022059() {
    super(28, SeriesType.POWER, 2);
  }
}
