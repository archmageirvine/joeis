package irvine.oeis.a333;

import java.util.TreeSet;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.Sequence1;

/**
 * A333677 Numbers whose divisors can be partitioned into two disjoint sets whose sums are consecutive Fibonacci numbers.
 * @author Gregory Morse
 */
public class A333677 extends Sequence1 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;
  private final TreeSet<Z> mPending = new TreeSet<>();

  @Override
  public Z next() {
    Z sum = mA.add(mB);
    // sigma(k)/k = H over the reciprocal divisors, at most
    // 1+floor(log2(k)) by grouping 2^j through 2^(j+1)-1.
    while (mPending.isEmpty() || sum.compareTo(mPending.first().multiply(mPending.first().bitLength())) <= 0) {
      for (final Z n : InverseSigma.inverseSigma(sum, 1)) {
        if (DivisorSetPartitions.divisorSubset(n.longValueExact(), mA.longValueExact())) {
          mPending.add(n);
        }
      }
      mA = mB;
      mB = sum;
      sum = mA.add(mB);
    }
    return mPending.pollFirst();
  }
}
