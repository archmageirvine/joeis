package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340913 E.g.f.: Sum_{n&gt;=0} x^n * exp( 2*x*exp(n*x) ) / n!.
 * @author Sean A. Irvine
 */
public class A340913 extends EgfSequence {

  /** Construct the sequence. */
  public A340913() {
    super(0, Series.createSum("2^k*x^k * exp( x*exp(k*x) ) / k!", 0));
  }
}
