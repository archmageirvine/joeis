package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022076 Theta series of D*_23 lattice.
 * @author Sean A. Irvine
 */
public class A022076 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022076() {
    super(23, SeriesType.DUAL, 1);
  }
}
