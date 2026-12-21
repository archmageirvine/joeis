package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340451 E.g.f.: Sum_{n&gt;=0} x^n * cosh(2^n*x) / n!.
 * @author Sean A. Irvine
 */
public class A340451 extends EgfSequence {

  /** Construct the sequence. */
  public A340451() {
    super(0, Series.createSum("x^k * cosh(2^k*x)/k!", 0));
  }
}
