package irvine.oeis.a058;

import irvine.math.series.Series;
import irvine.oeis.a014.A014535;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058520 Sequences of B-trees of order 3 with n labeled leaves.
 * @author Sean A. Irvine
 */
public class A058520 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A058520() {
    super(0, SQ.divide(SQ.one(), SQ.subtract(SQ.one(), Series.create(new A014535()))));
  }
}
