package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055403 Number of points in N^4 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055403 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055403() {
    super(4, SeriesType.BALL, 1);
  }
}
