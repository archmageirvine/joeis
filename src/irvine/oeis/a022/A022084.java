package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022084 Theta series of D*_31 lattice.
 * @author Sean A. Irvine
 */
public class A022084 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022084() {
    super(31, SeriesType.DUAL, 1);
  }
}
