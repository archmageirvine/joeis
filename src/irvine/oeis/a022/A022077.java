package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022077 Theta series of D*_24 lattice.
 * @author Sean A. Irvine
 */
public class A022077 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022077() {
    super(24, SeriesType.DUAL, 4);
  }
}
