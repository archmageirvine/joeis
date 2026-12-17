package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022068 Theta series of D*_15 lattice.
 * @author Sean A. Irvine
 */
public class A022068 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022068() {
    super(15, SeriesType.DUAL, 1);
  }
}
