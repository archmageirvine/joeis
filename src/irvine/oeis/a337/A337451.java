package irvine.oeis.a337;

import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.Sequence0;

/**
 * A337451 Number of relatively prime strict compositions of n with no 1's.
 * @author Gregory Morse
 */
public class A337451 extends Sequence0 {

  private final DistinctCompositionCounts mCounts = new DistinctCompositionCounts();
  private final Function<Long, Z> mAll = mCounts.arithmetic(1, 1, 1, false);
  private final Function<Long, Z> mNoOnes = mCounts.arithmetic(2, 1, 1, false);
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z sum = mNoOnes.apply(mN);
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (!d.equals(Z.ONE)) {
        sum = sum.add(mAll.apply(mN / d.longValue()).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum;
  }
}
