package irvine.oeis.a191;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A191460 Expansion of e.g.f.: A(x) = Sum_{n&gt;=0} binomial(x^n, n).
 * @author Sean A. Irvine
 */
public class A191460 extends EgfSequence {

  /** Construct the sequence. */
  public A191460() {
    super(0, SQ.add(SQ.one(), Series.createSum("log(1 + x^k)^k/k!", 1)));
  }
}
