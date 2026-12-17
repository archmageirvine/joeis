package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022065 Theta series of D*_12 lattice.
 * @author Sean A. Irvine
 */
public class A022065 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022065() {
    super(12, SeriesType.DUAL, 4);
  }
}
