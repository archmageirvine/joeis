package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326093 E.g.f.: Sum_{n&gt;=0} ((1+x)^n + 3)^n * x^n/n!.
 * @author Sean A. Irvine
 */
public class A326093 extends EgfSequence {

  /** Construct the sequence. */
  public A326093() {
    super(0, Series.createSum("((1+x)^k + 3)^k * x^k/k!", 0));
  }
}
