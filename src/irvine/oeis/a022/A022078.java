package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022078 Theta series of D*_25 lattice.
 * @author Sean A. Irvine
 */
public class A022078 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022078() {
    super(25, SeriesType.DUAL, 1);
  }
}
