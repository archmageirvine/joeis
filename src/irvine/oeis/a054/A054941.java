package irvine.oeis.a054;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A054941 Number of weakly connected oriented graphs on n labeled nodes.
 * @author Sean A. Irvine
 */
public class A054941 extends EgfSequence {

  /** Construct the sequence. */
  public A054941() {
    super(1, RationalSeriesEnum.LOG1P.s(SQ.subtract(Series.createEgf(new LambdaSequence(0, n -> Z.THREE.pow(n * (n - 1L) / 2))), SQ.one())));
  }
}
