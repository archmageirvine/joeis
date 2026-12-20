package irvine.oeis.a248;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A248655 E.g.f.: Sum_{n&gt;=0} x^n * (2*exp(n*x) - 1)^n.
 * @author Sean A. Irvine
 */
public class A248655 extends EgfSequence {

  /** Construct the sequence. */
  public A248655() {
    super(0, Series.createSum("(2*x)^k * exp(k^2*x) / (1 + x*exp(k*x))^(k+1)", 0));
  }
}
