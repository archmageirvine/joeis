package irvine.oeis.a387;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A387017 Expansion of (Product_{k&gt;=1} (1 - x^k)^2/(1 - 5*x^k + x^(2*k)) - 1)/3.
 * @author Sean A. Irvine
 */
public class A387017 extends GfSequence {

  /** Construct the sequence. */
  public A387017() {
    super(1, SQ.divide(Series.createProduct("(1 - x^k)^2/(1 - 5*x^k + x^(2*k))", 1), Q.THREE));
  }
}
