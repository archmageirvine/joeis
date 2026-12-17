package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022044 Theta series of D_13 lattice.
 * @author Sean A. Irvine
 */
public class A022044 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022044() {
    super(13, SeriesType.POWER, 2);
  }
}
