package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340335 E.g.f.: Sum_{n&gt;=0} x^n * exp(2^n*x).
 * @author Sean A. Irvine
 */
public class A340335 extends EgfSequence {

  /** Construct the sequence. */
  public A340335() {
    super(0, Series.createSum("x^k * exp(2^k*x)", 0));
  }
}
