package irvine.oeis.a389;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A389510 Number of integer compositions of n in which runs of 1's all have length &lt;= 1, runs of 2's all have length &lt;= 2, runs of 3's all have length &lt;= 3, etc.
 * @author Sean A. Irvine
 */
public class A389510 extends GfSequence {

  /** Construct the sequence. */
  public A389510() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("(x^(k+k^2) - x^k)/(x^(k+k^2) - 1)", 1))));
  }
}
