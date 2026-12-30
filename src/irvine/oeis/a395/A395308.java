package irvine.oeis.a395;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A395308 Inverse permutation to A395306.
 * @author Gregory Morse
 */
public class A395308 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // Order binary subsets by the sum of their one-based positions,
    // breaking ties in decreasing numerical order.
    int weight = 0;
    for (int j = 0; j < mN.bitLength(); ++j) {
      if (mN.testBit(j)) {
        weight += j + 1;
      }
    }
    Z rank = Z.ZERO;
    for (int k = 0; k <= weight; ++k) {
      rank = rank.add(Functions.DISTINCT_PARTITIONS.z(k));
    }
    // Subtract the subsets of this weight not exceeding the input.
    final Z[] counts = new Z[weight + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    int lower = 0;
    for (int j = 1; j <= mN.bitLength(); ++j) {
      if (mN.testBit(j - 1)) {
        lower += j;
        rank = rank.subtract(counts[lower]);
      }
      for (int k = weight; k >= j; --k) {
        counts[k] = counts[k].add(counts[k - j]);
      }
    }
    return rank.subtract(1);
  }
}
