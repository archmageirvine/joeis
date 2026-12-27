package irvine.oeis.a268;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A268698 Total number of sequences with p_j copies of j and longest increasing subsequence of length k summed over all partitions [p_1, p_2, ..., p_k] of n.
 * @author Gregory Morse
 */
public class A268698 extends MemoryFunctionInt3Sequence<Z[]> {

  private final boolean mDistinct;
  private final boolean mOrdered;
  private int mN = -1;

  protected A268698(final boolean distinct, final boolean ordered) {
    super(0);
    mDistinct = distinct;
    mOrdered = ordered;
  }

  /** Construct the sequence. */
  public A268698() {
    this(false, false);
  }

  @Override
  protected Z[] compute(final int n, final int k, final int min) {
    final Z[] sum = new Z[n - k + 1];
    Arrays.fill(sum, Z.ZERO);
    if (k == 1) {
      A268667.addProduct(sum, new Z[] {Z.ONE}, n);
    } else {
      final int max = (n - (mDistinct ? k * (k - 1) / 2 : 0)) / k;
      for (int m = min; m <= max; ++m) {
        A268667.addProduct(sum, get(n - m, k - 1, mDistinct ? m + 1 : m), m);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; (mDistinct ? k * (k + 1L) / 2 : k) <= mN; ++k) {
      final Z t = A268667.count(mN, get(mN, k, 1));
      sum = sum.add(mOrdered ? t.multiply(Functions.FACTORIAL.z(k)) : t);
    }
    return sum;
  }
}
