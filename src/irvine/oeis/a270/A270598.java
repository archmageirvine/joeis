package irvine.oeis.a270;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A270598 E.g.f.: Product_{k&gt;0} (1 + tanh(x^k/k)).
 * @author Sean A. Irvine
 */
public class A270598 extends EgfSequence {

  /** Construct the sequence. */
  public A270598() {
    super(0, Series.createProduct("exp(x^k/k)/cosh(x^k/k)", 1));
  }
}
