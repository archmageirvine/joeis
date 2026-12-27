package irvine.oeis.a161;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A161408 Number of partitions of n^2 into parts greater than n.
 * @author Gregory Morse
 */
public class A161408 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int weight = Math.multiplyExact(mN, mN);
    final Z[] p = new Z[weight + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    Z sum = Z.ZERO;
    // Remove n+1 from each of k parts and conjugate.
    for (int k = 1, r = weight - mN - 1; r >= 0; ++k, r -= mN + 1) {
      for (int j = k; j <= r; ++j) {
        p[j] = p[j].add(p[j - k]);
      }
      sum = sum.add(p[r]);
    }
    return sum;
  }
}
