package irvine.oeis.a062;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A062738 Number of connected labeled relations.
 * @author Sean A. Irvine
 */
public class A062738 extends EgfSequence {

  /** Construct the sequence. */
  public A062738() {
    super(0, SQ.add(SQ.one(), RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.createEgf(new LambdaSequence(0, n -> Z.ONE.shiftLeft((long) n * n))), SQ.one()))));
  }
}
