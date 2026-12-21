package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326428 E.g.f.: Sum_{n&gt;=0} (exp(n*x) + 1)^n * exp(-x*exp(n*x)) * x^n / n!.
 * @author Sean A. Irvine
 */
public class A326428 extends EgfSequence {

  /** Construct the sequence. */
  public A326428() {
    super(0, Series.createSum("(exp(k*x) + 1)^k * exp(-x*exp(k*x)) * x^k / k!", 0));
  }
}
