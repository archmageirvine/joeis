package irvine.oeis.a303;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A303919 G.f.: Sum_{n&gt;=0} ((1+x)^n - 1)^n / (1+x - x*(1+x)^n)^(n+1).
 * @author Sean A. Irvine
 */
public class A303919 extends GfSequence {

  /** Construct the sequence. */
  public A303919() {
    super(0, Series.createSum("((1+x)^k - 1)^k / (1+x - x*(1+x)^k)^(k+1)", 0));
  }
}
