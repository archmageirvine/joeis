package irvine.oeis.a355;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A355423 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(Sum_{j=1..k} (exp(j*x) - 1)).
 * @author Gregory Morse
 */
public class A355423 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A355423() {
    super(0, 0, 0,
      k -> SQ.substitute(RationalSeriesEnum.EXP.s(), Series.createSum("exp(k*x)-1", 1, n -> (long) k)));
  }
}
