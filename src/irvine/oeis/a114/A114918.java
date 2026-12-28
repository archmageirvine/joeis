package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A114918 Number of partitions of {1,..,n} into parts of sizes that are multiples of 2 and 3.
 * @author Sean A. Irvine
 */
public class A114918 extends EgfSequence {

  /** Construct the sequence. */
  public A114918() {
    super(0, RationalSeriesEnum.EXP.s(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ZERO;
        }
        if ((n & 1) == 0 || n % 3 == 0) {
          return new Q(Z.ONE, Functions.FACTORIAL.z(n));
        }
        return Q.ZERO;
      }
    }));
  }
}
