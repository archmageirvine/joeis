package irvine.oeis.a259;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A259202 E.g.f.: Sum_{n&gt;=0} x^n * (1 + x^n)^n * exp(2*x^(n+1)) / n!.
 * @author Sean A. Irvine
 */
public class A259202 extends EgfSequence {

  /** Construct the sequence. */
  public A259202() {
    super(0, Series.createSum("x^k * (2 + x^k)^k * exp(x^(k+1)) / k!", 0));
  }
}
