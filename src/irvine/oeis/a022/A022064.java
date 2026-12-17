package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022064 Theta series of D*_11 lattice.
 * @author Sean A. Irvine
 */
public class A022064 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022064() {
    super(11, SeriesType.DUAL, 1);
  }
}
