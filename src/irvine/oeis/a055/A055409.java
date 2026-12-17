package irvine.oeis.a055;

import irvine.oeis.gf.ThetaPowerSequence;

/**
 * A055409 Number of points in N^10 of norm &lt;= n.
 * @author Sean A. Irvine
 */
public class A055409 extends ThetaPowerSequence {

  /** Construct the sequence. */
  public A055409() {
    super(10, SeriesType.BALL, 1);
  }
}
