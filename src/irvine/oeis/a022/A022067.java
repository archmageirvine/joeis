package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022067 Theta series of D*_14 lattice.
 * @author Sean A. Irvine
 */
public class A022067 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022067() {
    super(14, SeriesType.DUAL, 2);
  }
}
