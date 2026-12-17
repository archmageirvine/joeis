package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022066 Theta series of D*_13 lattice.
 * @author Sean A. Irvine
 */
public class A022066 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022066() {
    super(13, SeriesType.DUAL, 1);
  }
}
