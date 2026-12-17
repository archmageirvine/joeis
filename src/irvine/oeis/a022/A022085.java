package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022085 Theta series of D*_32 lattice.
 * @author Sean A. Irvine
 */
public class A022085 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022085() {
    super(32, SeriesType.DUAL, 4);
  }
}
