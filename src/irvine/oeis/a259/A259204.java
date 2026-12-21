package irvine.oeis.a259;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A259204 E.g.f.: Sum_{n&gt;=0} x^n * (1 + x^n)^n * exp(4*x^(n+1)) / n!.
 * @author Sean A. Irvine
 */
public class A259204 extends EgfSequence {

  /** Construct the sequence. */
  public A259204() {
    super(0, Series.createSum("x^k * (4 + x^k)^k * exp(x^(k+1)) / k!", 0));
  }
}
