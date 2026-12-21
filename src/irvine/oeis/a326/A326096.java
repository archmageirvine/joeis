package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A326096 E.g.f.: Sum_{n&gt;=0} ((1+x)^n + 1)^n * x^n/n!.
 * @author Sean A. Irvine
 */
public class A326096 extends EgfSequence {

  /** Construct the sequence. */
  public A326096() {
    super(0, Series.createSum("((1+x)^k + 1)^k * x^k/k!", 0));
  }
}
