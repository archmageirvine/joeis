package irvine.oeis.a365;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A365390 Inverse permutation of A356867, where A356867 is Sycamore's Doudna variant D(3).
 * @author Gregory Morse
 */
public class A365390 extends CachedSequence {

  private final List<Z> mPowers = new ArrayList<>(List.of(Z.ONE));

  /** Construct the sequence. */
  public A365390() {
    super(1);
  }

  private Z nextBlock(final Z limit) {
    while (mPowers.get(mPowers.size() - 1).compareTo(limit) < 0) {
      mPowers.add(mPowers.get(mPowers.size() - 1).multiply(3));
    }
    final int pos = Collections.binarySearch(mPowers, limit);
    return mPowers.get(pos < 0 ? -1 - pos : pos);
  }

  @Override
  protected Z compute(final Z n) {
    Z best = null;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (!p.equals(Z.THREE)) {
        final Z seed = n.divide(p);
        final Z k = a(seed);
        Z earlier = Z.ZERO;
        for (Z q = Z.TWO; q.compareTo(p) < 0; q = q.equals(Z.TWO) ? Z.FIVE : Functions.NEXT_PRIME.z(q)) {
          earlier = earlier.max(a(seed.multiply(q)));
        }
        // A block admits the predecessor when 2*b > k. Its turn b+k
        // must also come after all smaller prime multiples of the seed.
        final Z limit = k.divide2().max(earlier.subtract(k)).add(1);
        final Z index = nextBlock(limit).add(k);
        best = best == null ? index : best.min(index);
      }
    }
    return best == null ? n : best;
  }
}
