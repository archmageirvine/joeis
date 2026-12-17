package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055406 Number of points in N^7 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055406 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055406() {
    super(7, SeriesType.BALL, 1);
  }
}
