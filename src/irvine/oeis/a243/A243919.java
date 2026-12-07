package irvine.oeis.a243;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A243919 G.f.: Sum_{n&gt;=0} (x^n - 1)^n * x^n / (1-x)^(n+1).
 * @author Sean A. Irvine
 */
public class A243919 extends GfSequence {

  /** Construct the sequence. */
  public A243919() {
    super(0, Series.createSum("x^(k*(k+1)) / (1-x + x^(k+1))^(k+1)", 0));
  }
}

