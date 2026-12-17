package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022075 Theta series of D*_22 lattice.
 * @author Sean A. Irvine
 */
public class A022075 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022075() {
    super(22, SeriesType.DUAL, 2);
  }
}
