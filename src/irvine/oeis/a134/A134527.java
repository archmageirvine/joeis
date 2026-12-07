package irvine.oeis.a134;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A134527 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} [x*A(x)]^(2^n-1).
 * @author Sean A. Irvine
 */
public class A134527 extends GfSequence {

  /** Construct the sequence. */
  public A134527() {
    super(0, SQ.shift(SQ.reversion(SQ.divide(SQ.x(), Series.createSum("x^(2^k-1)", 0))), -1));
  }
}

