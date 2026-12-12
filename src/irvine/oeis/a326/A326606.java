package irvine.oeis.a326;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326606 G.f.: [ Sum_{n&gt;=0} (2*n + 1) * x^n * (9 - x^n)^n ]^(1/3).
 * @author Sean A. Irvine
 */
public class A326606 extends GfSequence {

  /** Construct the sequence. */
  public A326606() {
    super(0, SQ.powE(Series.createSum("(-1)^k * (2*k+1 + 9*x^(k+1)) * x^(k*(k+1)) / (1 - 9*x^(k+1))^(k+2)", 0), Q.ONE_THIRD));
  }
}
