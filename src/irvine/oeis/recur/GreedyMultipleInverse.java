package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Invert a greedy least-unused-multiple permutation built in dyadic blocks.
 * @author Gregory Morse
 */
public class GreedyMultipleInverse extends Sequence1 {

  private final boolean mReflected;
  private final List<Z> mPositions = new ArrayList<>();
  private final List<Z> mNext = new ArrayList<>();

  /**
   * Construct the inverse.
   * @param reflected reflect earlier positions about powers of two rather than translate them
   */
  protected GreedyMultipleInverse(final boolean reflected) {
    mReflected = reflected;
    // Stream zero assigns the least unused number at each new root.
    mPositions.add(Z.ZERO);
    mNext.add(Z.ONE);
  }

  @Override
  public Z next() {
    final int n = mPositions.size();
    Z pos = mNext.get(0);
    int source = 0;
    // Only a proper divisor d can produce n. The first unfilled slot
    // of each such stream must take n if it comes before the others:
    // all smaller multiples are already assigned and n is still free.
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValue();
      if (k < n && (pos == null || mNext.get(k).compareTo(pos) < 0)) {
        pos = mNext.get(k);
        source = k;
      }
    }
    if (source == 0) {
      mNext.set(0, mReflected ? pos.multiply2() : null);
    } else {
      final Z parent = mPositions.get(source);
      mNext.set(source, mReflected ? pos.multiply2().add(parent) : pos.multiply2().subtract(parent));
    }
    mPositions.add(pos);
    // Children of i are 2*p-i for powers p > i, or p+i for powers p >= i.
    mNext.add(mReflected ? Z.ONE.shiftLeft(pos.bitLength() + 1).subtract(pos) : Z.ONE.shiftLeft(pos.subtract(1).bitLength()).add(pos));
    return pos;
  }
}
