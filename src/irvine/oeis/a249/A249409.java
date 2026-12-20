package irvine.oeis.a249;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A249409 E.g.f.: Sum_{n&gt;=0} x^n * (exp(n*x) - 1)^n.
 * @author Sean A. Irvine
 */
public class A249409 extends EgfSequence {

  /** Construct the sequence. */
  public A249409() {
    super(0, Series.createSum("x^k * exp(k^2*x) / (1 + x*exp(k*x))^(k+1)", 0));
  }
}
