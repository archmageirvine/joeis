package irvine.oeis.a399;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A399844 Number of compositions (ordered partitions) of n such that (greatest part) - (least part) &lt;= number of parts.
 * @author Sean A. Irvine
 */
public class A399844 extends GfSequence {

  /** Construct the sequence. */
  public A399844() {
    super(1, Series.createSum("x^k * ( (1 - x^(k+1))^k - x^k*(1 - x^k)^k ) / ( (1 - x)^k * (1 - x^k) )", 1));
  }
}
