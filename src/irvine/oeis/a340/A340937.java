package irvine.oeis.a340;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A340937 E.g.f.: Sum_{n&gt;=0} log(1+x)^n * (1-x)^(2^n) / n!, an even function.
 * @author Sean A. Irvine
 */
public class A340937 extends EgfSequence {

  /** Construct the sequence. */
  public A340937() {
    super(0, 2, Series.createSum("log(1-x)^k * (1+x)^(2^k) / k!", 0));
  }
}
