package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055408 Number of points in N^9 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055408 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055408() {
    super(9, SeriesType.BALL, 1);
  }
}
