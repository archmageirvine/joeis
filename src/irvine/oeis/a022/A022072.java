package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022072 Theta series of D*_19 lattice.
 * @author Sean A. Irvine
 */
public class A022072 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022072() {
    super(19, SeriesType.DUAL, 1);
  }
}
