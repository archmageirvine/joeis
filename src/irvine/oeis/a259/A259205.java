package irvine.oeis.a259;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A249409 E.g.f.: Sum_{n&gt;=0} x^n * (exp(n*x) - 1)^n.
 * @author Sean A. Irvine
 */
public class A259205 extends EgfSequence {

  /** Construct the sequence. */
  public A259205() {
    super(0, Series.createSum("x^k * (3 + x^k)^k * exp(2*x^(k+1)) / k!", 0));
  }
}
