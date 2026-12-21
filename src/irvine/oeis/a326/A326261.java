package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326261 E.g.f.: Sum_{n&gt;=0} (3 + exp(n*x))^n * x^n/n!.
 * @author Sean A. Irvine
 */
public class A326261 extends EgfSequence {

  /** Construct the sequence. */
  public A326261() {
    super(0, Series.createSum("(3 + exp(k*x))^k * x^k/k!", 0));
  }
}
