package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022081 Theta series of D*_28 lattice.
 * @author Sean A. Irvine
 */
public class A022081 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022081() {
    super(28, SeriesType.DUAL, 4);
  }
}
