package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002144;
import irvine.oeis.a002.A002145;
import java.util.ArrayList;
import java.util.List;

/**
 * A323019 a(n) is the smallest k such that A316506(k) = n.
 * @author Gregory Morse
 */
public class A323019 extends Sequence0 {

  private final Sequence mSplit = new A002144();
  private final Sequence mInert = new A002145();
  private final List<Z> mSplitProducts = new ArrayList<>();
  private final List<Z> mInertProducts = new ArrayList<>();
  private int mN = -1;

  /** Construct the sequence. */
  public A323019() {
    mSplitProducts.add(Z.ONE);
    mInertProducts.add(Z.ONE);
  }

  private static Z product(final int n, final List<Z> prefix, final Sequence primes) {
    while (prefix.size() <= n) {
      prefix.add(prefix.get(prefix.size() - 1).multiply(primes.next()));
    }
    return prefix.get(n);
  }

  @Override
  public Z next() {
    ++mN;
    // Minimize the rank of the 2-Sylow component using the cheapest primes.
    // If an odd-prime rank exceeds this rank, the modulus is odd and contains
    // an inert prime q to at least the second power. Replacing one q by 2
    // produces a smaller modulus having the required rank.
    Z best = null;
    for (int d = 0; d <= Math.min(3, mN); ++d) {
      for (int s = 0; 2 * s + d <= mN; ++s) {
        final Z value = product(s, mSplitProducts, mSplit).multiply(product(mN - d - 2 * s, mInertProducts, mInert)).shiftLeft(d);
        best = best == null ? value : best.min(value);
      }
    }
    return best;
  }
}
