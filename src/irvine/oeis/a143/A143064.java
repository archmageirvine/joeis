package irvine.oeis.a143;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A143064 Expansion of a Ramanujan false theta series variation of A089801 in powers of x.
 * @author Sean A. Irvine
 */
public class A143064 extends GfSequence {

  /** Construct the sequence. */
  public A143064() {
    super(0, Series.createSum("((-1)^k) * x^(3*k^2 + 2*k) * (1 + x^(2*k + 1))", 0));
  }
}

