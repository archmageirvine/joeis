package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326091 E.g.f.: Sum_{n&gt;=0} (2 + exp(n*x))^n * x^n/n!.
 * @author Sean A. Irvine
 */
public class A326091 extends EgfSequence {

  /** Construct the sequence. */
  public A326091() {
    super(0, Series.createSum("(2 + exp(k*x))^k * x^k/k!", 0));
  }
}
