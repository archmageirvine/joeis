package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * Weighted set partitions by largest block size, with successive block
 * weights in the ratio given by the absolute value of an arithmetic progression.
 * @author Gregory Morse
 */
public class LargestBlockPartitionTriangle extends MemoryFunctionInt2Sequence<Z> {

  private final int mStart;
  private final int mStep;
  private int mN = 0;
  private int mM = 0;

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param start initial factor for a block of size two
   * @param step increment of the factor for each additional element
   */
  public LargestBlockPartitionTriangle(final int offset, final int start, final int step) {
    super(offset);
    mStart = start;
    mStep = step;
  }

  @Override
  protected Z compute(final int n, final int m) {
    if (n == 0) {
      return Z.ONE;
    }
    // Choose the block containing 1, subject to the size bound m.
    Z sum = Z.ZERO;
    Z weight = Z.ONE;
    for (int j = 1; j <= Math.min(n, m); ++j) {
      sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(weight).multiply(get(n - j, Math.min(m, n - j))));
      weight = weight.multiply(Math.abs(mStart + (j - 1L) * mStep));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return get(mN, mM).subtract(get(mN, mM - 1));
  }
}
