package irvine.oeis.a194;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A194017 E.g.f.: Sum_{n&gt;=0} x^n*cosh(n*x)^n.
 * @author Sean A. Irvine
 */
public class A194017 extends EgfSequence {

  /** Construct the sequence. */
  public A194017() {
    super(0, Series.createSum("x^k*cosh(k*x)^k", 0));
  }
}
