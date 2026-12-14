package irvine.oeis.a389;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A389511 Number of integer compositions of n whose maximal runs of k's all have length &gt; k, for all k.
 * @author Sean A. Irvine
 */
public class A389511 extends GfSequence {

  /** Construct the sequence. */
  public A389511() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("x^(k*(k+1))/(1 - x^k + x^(k*(k+1)))", 1))));
  }
}
