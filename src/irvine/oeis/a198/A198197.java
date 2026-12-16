package irvine.oeis.a198;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A198197 The q-exponential of x, E_q(x,q), evaluated at q=-x.
 * @author Sean A. Irvine
 */
public class A198197 extends GfSequence {

  /** Construct the sequence. */
  public A198197() {
    super(0, Series.createProduct("1 - (1+x)*(-x)^k", 1));
  }
}
