package irvine.oeis.a003;

import irvine.math.series.Series;
import irvine.oeis.a039.A039924;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A003116 Expansion of the reciprocal of the g.f. defining A039924.
 * @author Sean A. Irvine
 */
public class A003116 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A003116() {
    super(0, SQ.divide(SQ.one(), Series.create(new A039924())));
  }
}
