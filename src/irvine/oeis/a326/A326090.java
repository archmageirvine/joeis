package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326090 E.g.f.: Sum_{n&gt;=0} (1 + exp(n*x))^n * x^n/n!.
 * @author Sean A. Irvine
 */
public class A326090 extends EgfSequence {

  /** Construct the sequence. */
  public A326090() {
    super(0, Series.createSum("(1 + exp(k*x))^k * x^k/k!", 0));
  }
}
