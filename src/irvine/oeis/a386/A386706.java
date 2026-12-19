package irvine.oeis.a386;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A386706 Expansion of ((Product_{k&gt;=1} (1 - x^k)^2/(1 - 4*x^k + x^(2k))) - 1)/2.
 * @author Sean A. Irvine
 */
public class A386706 extends GfSequence {

  /** Construct the sequence. */
  public A386706() {
    super(0, SQ.divide(SQ.subtract(Series.createProduct("(1 - x^k)^2/(1 - 4*x^k + x^(2*k))", 1), SQ.one()), Q.TWO));
  }
}
