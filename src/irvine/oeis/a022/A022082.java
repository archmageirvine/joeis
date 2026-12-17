package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022082 Theta series of D*_29 lattice.
 * @author Sean A. Irvine
 */
public class A022082 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022082() {
    super(29, SeriesType.DUAL, 1);
  }
}
