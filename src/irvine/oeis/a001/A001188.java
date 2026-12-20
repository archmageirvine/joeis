package irvine.oeis.a001;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A001188 Number of even graphs with n edges.
 * @author Sean A. Irvine
 */
public class A001188 extends EgfSequence {

  /** Construct the sequence. */
  public A001188() {
    super(1, SQ.divide(SQ.add(RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.createEgf(new LambdaSequence(0, n -> Functions.BELL.z(n).square())), SQ.one())), RationalSeriesEnum.EXP.s(SQ.x())), Q.TWO));
  }
}
