package irvine.oeis.a248;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A248615 E.g.f.: Sum_{n&gt;=0} x^n * (1 + exp(n*x))^n.
 * @author Sean A. Irvine
 */
public class A248615 extends EgfSequence {

  /** Construct the sequence. */
  public A248615() {
    super(0, Series.createSum("x^k * exp(k^2*x) / (1 - x*exp(k*x))^(k+1)", 0));
  }
}
