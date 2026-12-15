package irvine.oeis.a399;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A399463 Number of compositions (ordered partitions) of n such that (greatest part) - (least part) = number of parts.
 * @author Sean A. Irvine
 */
public class A399463 extends GfSequence {

  /** Construct the sequence. */
  public A399463() {
    super(1, Series.createSum("x^k * ( (1 - x^(k+1))^k - (1 + x^k)*(1 - x^k)^k + x^k*(1 - x^(k-1))^k ) / ( (1 - x)^k * (1 - x^k) )", 1));
  }
}
