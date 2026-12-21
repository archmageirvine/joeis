package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340336 E.g.f.: Sum_{n&gt;=0} x^n * cosh(2^n*x).
 * @author Sean A. Irvine
 */
public class A340336 extends EgfSequence {

  /** Construct the sequence. */
  public A340336() {
    super(0, Series.createSum("x^k * cosh(2^k*x)", 0));
  }
}
