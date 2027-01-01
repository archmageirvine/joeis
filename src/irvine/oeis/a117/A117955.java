package irvine.oeis.a117;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117955 Number of partitions of n into exactly 2 types of odd parts.
 * @author Gregory Morse
 */
public class A117955 extends Sequence1 {

  private final List<Z> mOddDivisors = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mOddDivisors.size() + 1;
    mOddDivisors.add(Functions.SIGMA0.z(n >> Integer.numberOfTrailingZeros(n)));
    // Choose two sizes with positive multiplicities, then discard equal sizes.
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mOddDivisors.get(k - 1).multiply(mOddDivisors.get(n - k - 1)));
    }
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.isOdd()) {
        sum = sum.subtract(n / d.intValueExact() - 1);
      }
    }
    return sum.divide2();
  }
}
