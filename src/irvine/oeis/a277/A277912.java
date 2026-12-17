package irvine.oeis.a277;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A277912 Expansion of ((Product_{n&gt;=1} (1 - x^(11*n))/(1 - x^n)^11) - 1)/11 in powers of x.
 * @author Sean A. Irvine
 */
public class A277912 extends GfSequence {

  /** Construct the sequence. */
  public A277912() {
    super(0, SQ.divide(SQ.subtract(Series.createProduct("(1 - x^(11*k))/(1 - x^k)^11", 1), SQ.one()), Q.valueOf(11)));
  }
}
