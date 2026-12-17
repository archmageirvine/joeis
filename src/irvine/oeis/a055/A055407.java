package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055407 Number of points in N^8 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055407 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055407() {
    super(8, SeriesType.BALL, 1);
  }
}
