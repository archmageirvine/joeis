package irvine.oeis.a022;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A022080 Theta series of D*_27 lattice.
 * @author Sean A. Irvine
 */
public class A022080 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A022080() {
    super(27, SeriesType.DUAL, 1);
  }
}
