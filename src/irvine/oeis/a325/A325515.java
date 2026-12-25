package irvine.oeis.a325;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A325515 Sum of sums of omegas of the parts over all strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325515 extends Sequence0 {

  private final List<Integer> mWeights = new ArrayList<>(List.of(0));
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Sum over part types: q(x) * sum_d Omega(d) x^d/(1+x^d).
    int coefficient = 0;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      final int w = Functions.BIG_OMEGA.i(d);
      coefficient += mN / d.longValueExact() % 2 == 0 ? -w : w;
    }
    mWeights.add(coefficient);
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final int weight = mWeights.get(k);
      if (weight != 0) {
        total = total.add(Functions.DISTINCT_PARTITIONS.z(mN - k).multiply(weight));
      }
    }
    return total;
  }
}
