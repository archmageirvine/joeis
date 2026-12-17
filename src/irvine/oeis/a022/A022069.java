package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022069 Theta series of D*_16 lattice.
 * @author Sean A. Irvine
 */
public class A022069 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022069() {
    super(16, SeriesType.DUAL, 4);
  }
}
