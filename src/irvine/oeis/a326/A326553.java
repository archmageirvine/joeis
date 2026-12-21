package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326553 E.g.f. A(x) satisfies: Sum_{n&gt;=1} (-1)^(n-1) * A(x)^n / (n + A(x)^n) = x.
 * @author Sean A. Irvine
 */
public class A326553 extends EgfSequence {

  /** Construct the sequence. */
  public A326553() {
    super(1, SQ.reversion(Series.createSum("(-1)^(k-1) * x^k / (k + x^k)", 1)));
  }
}
