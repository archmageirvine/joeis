package irvine.oeis.a092;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A092430 Number of n-node labeled connected mating graphs, cf. A006024.
 * @author Sean A. Irvine
 */
public class A092430 extends EgfSequence {

  /** Construct the sequence. */
  public A092430() {
    super(2, RationalSeriesEnum.LOG1P.s(SQ.subtract(SQ.divide(SQ.add(SQ.one(), Series.createSum("2^(k*(k-1)/2)*log(1+x)^k/k!", 1)), SQ.onePlusXToTheN(1)), SQ.one())));
  }
}
