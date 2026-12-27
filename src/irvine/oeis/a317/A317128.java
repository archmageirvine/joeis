package irvine.oeis.a317;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A317128 Number of permutations of [n] whose lengths of increasing runs are Fibonacci numbers.
 * @author Gregory Morse
 */
public class A317128 extends Sequence0 {

  private final IntPredicate mAllowed;
  private final List<Z> mInverse = new ArrayList<>();
  private final List<Z> mCounts = new ArrayList<>();

  protected A317128(final IntPredicate allowed) {
    mAllowed = allowed;
  }

  /** Construct the sequence. */
  public A317128() {
    this(Predicates.FIBONACCI::is);
  }

  @Override
  public Z next() {
    // Run theorem: invert the allowed-length series first as an OGF, then as an EGF.
    final int n = mCounts.size();
    Z c = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      if (mAllowed.test(k)) {
        c = c.subtract(mInverse.get(n - k));
      }
    }
    mInverse.add(c);
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    Z bin = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      bin = bin.multiply(n - k + 1).divide(k);
      sum = sum.subtract(bin.multiply(mInverse.get(k)).multiply(mCounts.get(n - k)));
    }
    mCounts.add(sum);
    return sum;
  }
}
