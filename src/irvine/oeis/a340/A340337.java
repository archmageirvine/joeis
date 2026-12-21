package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340337 E.g.f.: Sum_{n&gt;=0} x^n * sinh(2^n*x).
 * @author Sean A. Irvine
 */
public class A340337 extends EgfSequence {

  /** Construct the sequence. */
  public A340337() {
    super(1, Series.createSum("x^k * sinh(2^k*x)", 0));
  }
}
