package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A221079 E.g.f.: Sum_{n&gt;=0} arctanh(n*x)^n/n!.
 * @author Sean A. Irvine
 */
public class A221079 extends EgfSequence {

  /** Construct the sequence. */
  public A221079() {
    super(0, Series.createSum("log( sqrt((1+k*x)/(1-k*x)) )^k / k!", 0));
  }
}
