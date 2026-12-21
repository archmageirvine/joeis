package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340452 E.g.f.: Sum_{n&gt;=0} x^n * sinh(2^n*x) / n!.
 * @author Sean A. Irvine
 */
public class A340452 extends EgfSequence {

  /** Construct the sequence. */
  public A340452() {
    super(1, Series.createSum("x^k * sinh(2^k*x)/k!", 0));
  }
}
