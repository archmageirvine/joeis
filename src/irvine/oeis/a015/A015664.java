package irvine.oeis.a015;

import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.gf.EgfSequence;

/**
 * A015664 Expansion of e.g.f. theta_3^(1/2).
 * @author Sean A. Irvine
 */
public class A015664 extends EgfSequence {

  /**
   * Expansion of theta_3 raised to the given half-integral power.
   * @param power twice the exponent
   */
  protected A015664(final int power) {
    super(0, SQ.pow(SQ.sqrt(RationalSeriesEnum.THETA3.s()), power));
  }

  /** Construct the sequence. */
  public A015664() {
    this(1);
  }
}
