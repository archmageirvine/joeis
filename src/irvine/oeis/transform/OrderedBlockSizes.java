package irvine.oeis.transform;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Sum of the sizes of a specified block over set partitions ordered within each partition by block minimum.
 * @author Gregory Morse
 */
public final class OrderedBlockSizes extends MemoryFunctionInt2<Z> {

  @Override
  protected Z compute(final int n, final int k) {
    if (k > n) {
      return Z.ZERO;
    }
    if (k == 1) {
      // Count the minimum in every partition, then count each other element sharing its block.
      return Functions.BELL.z(n).add(Functions.BELL.z(n - 1).multiply(n - 1));
    }
    Z sum = Z.ZERO;
    Z choose = Z.ONE;
    // Remove the first block, which contains 1 and j other elements.
    for (int j = 0; j <= n - k; ++j) {
      sum = sum.add(choose.multiply(get(n - 1 - j, k - 1)));
      choose = choose.multiply(n - 1L - j).divide(j + 1L);
    }
    return sum;
  }
}
