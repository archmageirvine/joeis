package irvine.oeis.a191;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A191461 Expansion of e.g.f.: A(x) = Sum_{n&gt;=0} binomial(x^n + n-1, n).
 * @author Sean A. Irvine
 */
public class A191461 extends EgfSequence {

  /** Construct the sequence. */
  public A191461() {
    super(0, SQ.add(SQ.one(), Series.createSum("(-1)^k * log(1 - x^k)^k/k!", 1)));
  }
}
