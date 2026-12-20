package irvine.oeis.a248;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A248471 E.g.f.: Sum_{n&gt;=0} x^n * (3*exp(n*x) - 2)^n.
 * @author Sean A. Irvine
 */
public class A248471 extends EgfSequence {

  /** Construct the sequence. */
  public A248471() {
    super(0, Series.createSum("(3*x)^k * exp(k^2*x) / (1 + 2*x*exp(k*x))^(k+1)", 0));
  }
}
