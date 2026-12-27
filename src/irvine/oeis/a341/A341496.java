package irvine.oeis.a341;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000009;

/**
 * A341496 Number of partitions of n with exactly one repeated part and that part is even.
 * @author Gregory Morse
 */
public class A341496 extends Sequence0 {

  private final List<Z> mDistinct = new ArrayList<>();
  private final List<Z> mDivisorCount = new ArrayList<>(List.of(Z.ZERO));
  private final A000009 mPartitions = new A000009();

  @Override
  public Z next() {
    final int n = mDistinct.size();
    mDistinct.add(mPartitions.next());
    while (mDivisorCount.size() <= n / 4) {
      mDivisorCount.add(Functions.SIGMA0.z(mDivisorCount.size()));
    }
    Z total = Z.ZERO;
    for (int k = 1; k <= n / 4; ++k) {
      total = total.add(mDivisorCount.get(k).multiply(mDistinct.get(n - 4 * k)));
    }
    return total;
  }
}
