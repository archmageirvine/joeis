package irvine.oeis.a091;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A091601 Number of compositions (ordered partitions) of n with designated summands.
 * @author Sean A. Irvine
 */
public class A091601 extends GfSequence {

  /** Construct the sequence. */
  public A091601() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createSum("x^k/(1-x^k+x^(2*k))", 1))));
  }
}
