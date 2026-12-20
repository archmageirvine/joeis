package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.gf.EgfSequence;

/**
 * A220754 Number of ordered triples (a,b,c) of elements of the symmetric group S_n such that the triple a,b,c generates a transitive group.
 * @author Sean A. Irvine
 */
public class A220754 extends EgfSequence {

  /** Construct the sequence. */
  public A220754() {
    super(1, RationalSeriesEnum.LOG1P.s(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n == 0 ? Q.ZERO : Q.valueOf(Functions.FACTORIAL.z(n).square());
      }
    }));
  }
}
