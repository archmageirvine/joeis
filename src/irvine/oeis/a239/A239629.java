package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002144;
import irvine.oeis.a002.A002145;
import java.util.ArrayList;
import java.util.List;

/**
 * A239629 Factored over the Gaussian integers, the least positive number having n prime factors, including units -1, i, and -i.
 * @author Gregory Morse
 */
public class A239629 extends Sequence1 {

  private final Sequence mSplit = new A002144();
  private final Sequence mInert = new A002145();
  private final List<Z> mSplitProducts = new ArrayList<>();
  private final List<Z> mInertProducts = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A239629() {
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
    if (++mN == 1) {
      return Z.ONE;
    }
    Z best = product(mN, mInertProducts, mInert);
    for (int r = 0; r <= 1; ++r) {
      for (int s = 0; r + 2 * s <= mN; ++s) {
        for (int unit = 0; unit <= 1; ++unit) {
          final int inert = mN - r - 2 * s - unit;
          if (inert < 0 || unit == 1 && r + s == 0) {
            continue;
          }
          final int change = unit == 0 ? (-(r + s) & 3) : (r + s) % 4 == 0 ? 1 : 0;
          final Z base = product(s, mSplitProducts, mSplit).multiply(product(inert, mInertProducts, mInert)).shiftLeft(r);
          final Z value = base.multiply((r == 1 ? Z.TWO : Z.FIVE).pow(change));
          best = best.min(value);
        }
      }
    }
    return best;
  }
}
