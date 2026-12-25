package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts unlabeled rooted trees with permitted outdegrees.
 * @author Gregory Morse
 */
public class UnorderedTreeDegreeSequence extends AbstractSequence {
  /** Outdegree constraint. */
  protected enum Mode {
    /** All outdegrees even. */
    EVEN,
    /** Outdegrees in the set 0, 1, 3. */
    UNARY_TERNARY,
    /** Outdegree two forbidden. */
    NO_BINARY,
    /** Outdegree one or two forbidden. */
    NO_UNARY_BINARY
  }

  private final Mode mMode;
  private int mN;
  private final List<Z> mTrees = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mSquare = new ArrayList<>();
  private final List<Z> mPositive = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mSigned = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mLog = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mSignedLog = new ArrayList<>(List.of(Z.ZERO));

  /**
   * Choose the allowed node degrees.
   * @param offset first sequence index
   * @param mode outdegree constraint
   */
  protected UnorderedTreeDegreeSequence(final int offset, final Mode mode) {
    super(offset);
    mMode = mode;
    mN = offset - 1;
  }

  private Z square(final int n) {
    Z value = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      value = value.add(mTrees.get(j).multiply(mTrees.get(n - j)));
    }
    return value;
  }

  private Z ternary(final int n) {
    Z value = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      value = value.add(mTrees.get(j).multiply(mSquare.get(n - j)));
    }
    for (int j = 1; 2 * j <= n; ++j) {
      value = value.add(mTrees.get(j).multiply(mTrees.get(n - 2 * j)).multiply(3));
    }
    if (n % 3 == 0) {
      value = value.add(mTrees.get(n / 3).multiply2());
    }
    return value.divide(6);
  }

  private void appendForestCount(final int n, final boolean signed) {
    final List<Z> logs = signed ? mSignedLog : mLog;
    final List<Z> forest = signed ? mSigned : mPositive;
    Z log = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        final long weight = signed && ((n / d) & 1) != 0 ? -d : d;
        log = log.add(mTrees.get(d).multiply(weight));
      }
    }
    logs.add(log);
    Z total = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      total = total.add(logs.get(j).multiply(forest.get(n - j)));
    }
    forest.add(total.divide(n));
  }

  private void appendTreeCount() {
    final int d = mTrees.size() - 1;
    final Z value;
    if (mMode == Mode.EVEN) {
      value = mPositive.get(d).add(mSigned.get(d)).divide2();
    } else {
      final Z square = square(d);
      mSquare.add(square);
      if (mMode == Mode.UNARY_TERNARY) {
        value = (d == 0 ? Z.ONE : mTrees.get(d)).add(ternary(d));
      } else {
        final Z pair = square.add((d & 1) == 0 ? mTrees.get(d / 2) : Z.ZERO).divide2();
        value = mPositive.get(d).subtract(pair).subtract(mMode == Mode.NO_UNARY_BINARY ? mTrees.get(d) : Z.ZERO);
      }
    }
    mTrees.add(value);
    if (mMode != Mode.UNARY_TERNARY) {
      appendForestCount(d + 1, false);
      if (mMode == Mode.EVEN) {
        appendForestCount(d + 1, true);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    final int n = mMode == Mode.EVEN ? 2 * mN + 1 : mN;
    while (mTrees.size() <= n) {
      appendTreeCount();
    }
    return mTrees.get(n);
  }
}
