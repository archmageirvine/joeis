package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055405 Number of points in N^6 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055405 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055405() {
    super(6, SeriesType.BALL, 1);
  }
}
