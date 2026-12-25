package irvine.oeis.a390;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A390048 Number of block-separated overpartitions of n.
 * @author Gregory Morse
 */
public class A390048 extends Sequence0 {

  private final ArrayList<Z> mPartitions = new ArrayList<>();
  private Z[] mKernel = {};
  private int mN = -1;

  private void expand(final int limit) {
    final Z[] kernel = new Z[limit];
    final Z[] denom = new Z[limit];
    Arrays.fill(kernel, Z.ZERO);
    Arrays.fill(denom, Z.ZERO);
    denom[0] = Z.ONE;
    Z weight = Z.ONE;
    Z next = Z.ONE;
    // Factor (1-x^j)^-1 out of each transfer matrix. The remaining
    // product is prod(1+B*x^j), where B^2=1-B and [1,0]*B*[1,1]^T=1.
    for (int k = 0; ; ++k) {
      final long shift = (long) k * (k + 1) / 2;
      if (shift >= limit) {
        break;
      }
      if (!weight.isZero()) {
        for (int n = (int) shift; n < limit; ++n) {
          kernel[n] = kernel[n].add(weight.multiply(denom[n - (int) shift]));
        }
      }
      for (int n = k + 1; n < limit; ++n) {
        denom[n] = denom[n].add(denom[n - k - 1]);
      }
      final Z after = weight.subtract(next);
      weight = next;
      next = after;
    }
    mKernel = kernel;
  }

  @Override
  public Z next() {
    if (++mN == mKernel.length) {
      expand(Math.max(16, 2 * mKernel.length));
    }
    mPartitions.add(Functions.PARTITIONS.z(mN));
    Z total = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      if (!mKernel[k].isZero()) {
        total = total.add(mKernel[k].multiply(mPartitions.get(mN - k)));
      }
    }
    return total;
  }
}
