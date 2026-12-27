package irvine.oeis.a343;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a008.A008578;
import irvine.oeis.gf.EgfSequence;

/**
 * A343623 E.g.f.: -log(1 - x - Sum_{k&gt;=2} prime(k-1) * x^k / k!).
 * @author Gregory Morse
 */
public class A343623 extends EgfSequence {

  /** Construct the sequence. */
  public A343623() {
    super(1, SQ.negate(RationalSeriesEnum.LOG1P.s(SQ.negate(Series.createEgf(new PrependSequence(0, new A008578(), Z.ZERO))))));
  }
}
