package irvine.oeis.a302;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A302399 Expansion of e.g.f. Product_{k&gt;=1} 1/(1 - exp(x)*x^k)^k.
 * @author Sean A. Irvine
 */
public class A302399 extends EgfSequence {

  /** Construct the sequence. */
  public A302399() {
    super(0, SQ.inverse(Series.createProduct("(1 - exp(x)*x^k)^k", 1)));
  }
}
