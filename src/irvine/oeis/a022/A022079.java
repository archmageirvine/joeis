package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022079 Theta series of D*_26 lattice.
 * @author Sean A. Irvine
 */
public class A022079 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022079() {
    super(26, SeriesType.DUAL, 2);
  }
}
