package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * The shift-Möbius transform and its inverse.
 * @author Gregory Morse
 */
public class ShiftMoebiusTransform extends Sequence1 {

  private final Sequence mSource;
  private final boolean mInverse;
  private final List<Z> mInput = new ArrayList<>();
  private int mN = 0;
  private Z[] mOutput = new Z[0];
  private boolean mDone;

  /**
   * Choose the source and direction of the transform.
   * @param source source terms, padded with zeros if finite
   * @param inverse true for the inverse shift-Möbius transform
   */
  protected ShiftMoebiusTransform(final Sequence source, final boolean inverse) {
    mSource = source;
    mInverse = inverse;
    mInput.add(Z.ZERO);
  }

  private static Z[] apply(Z[] a, final boolean inverse, final boolean transpose) {
    final int n = a.length - 1;
    final boolean ascending = inverse == transpose;
    // At shift s no off-diagonal entry is possible once s > n-2.
    for (int s = ascending ? 0 : n - 2; s >= 0 && s <= n - 2; s += ascending ? 1 : -1) {
      final Z[] next = a.clone();
      for (int c = 1; c <= (n - s) / 2; ++c) {
        for (int r = 2 * c + s, j = 2; r <= n; r += c + s, ++j) {
          final int from = transpose ? r : c;
          final int to = transpose ? c : r;
          if (!a[from].isZero()) {
            final int weight = inverse ? 1 : Functions.MOBIUS.i(j);
            if (weight != 0) {
              next[to] = next[to].signedAdd(weight > 0, a[from]);
            }
          }
        }
      }
      a = next;
    }
    return a;
  }

  /**
   * Get a row of the transform matrix; slot zero is unused.
   * @param n one-based row index
   * @param inverse whether to return the inverse transform row
   * @return the coefficient row
   */
  public static Z[] row(final int n, final boolean inverse) {
    final Z[] seed = new Z[n + 1];
    Arrays.fill(seed, Z.ZERO);
    seed[n] = Z.ONE;
    return apply(seed, inverse, true);
  }

  @Override
  public Z next() {
    if (++mN >= mOutput.length) {
      final int extent = mN + Math.max(8, mN / 4);
      while (mInput.size() <= extent) {
        final Z value = mDone ? null : mSource.next();
        mDone = value == null;
        mInput.add(mDone ? Z.ZERO : value);
      }
      mOutput = apply(mInput.toArray(new Z[0]), mInverse, false);
    }
    return mOutput[mN];
  }
}
