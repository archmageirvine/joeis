package irvine.oeis.a369;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A369195 Irregular triangle read by rows where T(n,k) is the number of labeled connected loop-graphs covering n vertices with k edges.
 * @author Gregory Morse
 */
public class A369195 extends MemoryFunctionInt2Sequence<Z> {

  private int mN = 0;
  private int mK = -1;

  /** Construct the sequence. */
  public A369195() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n <= 1) {
      return n == k ? Z.ONE : Z.ZERO;
    }
    if (k < n - 1) {
      return Z.ZERO;
    }
    // Subtract graphs with a proper component containing vertex 1.
    Z sum = Binomial.binomial(n * (n + 1L) / 2, k);
    for (int j = 1; j < n; ++j) {
      final int edges = (n - j) * (n - j + 1) / 2;
      Z ways = Z.ZERO;
      for (int i = Math.max(j - 1, k - edges); i <= Math.min(k, j * (j + 1) / 2); ++i) {
        final Z connected = j == 1 && i == 0 ? Z.ONE : get(j, i);
        ways = ways.add(connected.multiply(Binomial.binomial(edges, k - i)));
      }
      sum = sum.subtract(Binomial.binomial(n - 1, j - 1).multiply(ways));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mK > mN * (mN + 1) / 2) {
      ++mN;
      mK = 0;
    }
    return get(mN, mK);
  }
}
