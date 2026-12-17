package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022060 Theta series of D_29 lattice.
 * @author Sean A. Irvine
 */
public class A022060 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022060() {
    super(29, SeriesType.POWER, 2);
  }
}
