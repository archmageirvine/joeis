package irvine.oeis.a256;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A256272 G.f.: Sum_{n&gt;=1} Pell(n+1) * x^n / (1 - x^n), where Pell(n) = A000129(n).
 * @author Sean A. Irvine
 */
public class A256272 extends GfSequence {

  /** Construct the sequence. */
  public A256272() {
    super(1, Series.createSum("x^k * (2 + x^k) / (1 - 2*x^k - x^(2*k))", 1));
  }
}

