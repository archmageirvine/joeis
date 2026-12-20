package irvine.oeis.a202;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A202360 Expansion of e.g.f. A(x) = Sum_{n&gt;=0} 2^n * binomial(x^n + n-1, n).
 * @author Sean A. Irvine
 */
public class A202360 extends EgfSequence {

  /** Construct the sequence. */
  public A202360() {
    super(0, SQ.add(SQ.one(), Series.createSum("(-1)^k * log(1 - 2*x^k)^k/k!", 1)));
  }
}
