package irvine.oeis.a357;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A357643 Number of integer compositions of n into parts that are alternately equal and unequal.
 * @author Sean A. Irvine
 */
public class A357643 extends GfSequence {

  /** Construct the sequence. */
  public A357643() {
    super(0, SQ.divide(SQ.add(SQ.one(), Series.createSum("x^k/(1 + x^(2*k))", 1)),
      SQ.subtract(SQ.one(), Series.createSum("x^(2*k)/(1 + x^(2*k))", 1, k -> k / 2))));
  }
}
