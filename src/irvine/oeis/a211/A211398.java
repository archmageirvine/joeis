package irvine.oeis.a211;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A211398 E.g.f.: Sum_{n&gt;=0} log( Sum_{k&gt;=0} (n+k)^k*x^k/k! )^n / n!.
 * @author Sean A. Irvine
 */
public class A211398 extends EgfSequence {

  /** Construct the sequence. */
  public A211398() {
    super(0, Series.createSum("log( (LambertW(-x)/(-x))^k / (1+LambertW(-x)) )^k / k!", 0));
  }
}
