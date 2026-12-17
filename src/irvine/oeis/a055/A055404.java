package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055404 Number of points in N^5 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055404 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055404() {
    super(5, SeriesType.BALL, 1);
  }
}
