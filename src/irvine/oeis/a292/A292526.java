package irvine.oeis.a292;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A292526 Expansion of x^1 * (1-x^1) / (1+x^1)^2 - x^4 * (1-x^3) * (1+x^3)^2 + x^9 * (1-x^5) / (1+x^5)^2 - ... in powers of x.
 * @author Sean A. Irvine
 */
public class A292526 extends GfSequence {

  /** Construct the sequence. */
  public A292526() {
    super(0, Series.createSum("((-1)^(k+1)) * x^(k^2) * (1 - x^(2*k-1)) / (1 + x^(2*k-1))^2", 1));
  }
}
