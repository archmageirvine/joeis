package irvine.oeis.a317;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A317166 Number of permutations of [n] with distinct lengths of increasing runs.
 * @author Gregory Morse
 */
public class A317166 extends Sequence0 {

  private final IntPredicate mAllowed;
  private final Map<Integer, Z[][]> mWeights = new HashMap<>();
  private final Map<Z, State> mCache = new HashMap<>();
  private int mN = -1;
  private int mSize;

  protected A317166(final IntPredicate allowed) {
    mAllowed = allowed;
    mCache.put(Z.ZERO, new State(0, new State[0], Z.ONE));
  }

  /** Construct the sequence. */
  public A317166() {
    this(k -> true);
  }

  private Z[][] weights(final int n) {
    final Z[][] weights = new Z[1 + (int) Math.sqrt(2.0 * n)][n + 1];
    final Z[] row = weights[0];
    row[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      row[k] = row[k - 1].multiply(n + 1 - k).divide(k);
    }
    return weights;
  }

  private static final class State {
    private final int mTotal;
    private final State[] mWithout;
    private final Z mValue;

    private State(final int total, final State[] without, final Z value) {
      mTotal = total;
      mWithout = without;
      mValue = value;
    }
  }

  // Remove indices in descending order so each subset is visited once.
  private Z merge(final State state, final int limit, final int depth, final Z[][] weights) {
    final Z[] row = weights[depth];
    if (row[state.mTotal] == null) {
      final Z t = weights[0][state.mTotal].multiply(Functions.FACTORIAL.z(depth));
      row[state.mTotal] = (depth & 1) == 1 ? t : t.negate();
    }
    Z sum = row[state.mTotal].multiply(state.mValue);
    for (int i = 0; i < limit; ++i) {
      sum = sum.add(merge(state.mWithout[i], i, depth + 1, weights));
    }
    return sum;
  }

  // Inclusion-exclusion on missing descents: merge the first j runs into one
  // increasing block. Their distinct lengths can occur in any of j! orders.
  private State state(final Z mask, final int n) {
    final State known = mCache.get(mask);
    if (known != null) {
      return known;
    }
    final State[] without = new State[mask.bitCount()];
    final Z[][] weights = mWeights.computeIfAbsent(n, this::weights);
    Z sum = Z.ZERO;
    Z t = mask;
    for (int i = 0; i < without.length; ++i) {
      final int bit = t.getLowestSetBit();
      without[i] = state(mask.clearBit(bit), n - bit - 1);
      sum = sum.add(merge(without[i], i, 1, weights));
      t = t.clearBit(bit);
    }
    final State res = new State(n, without, sum);
    mCache.put(mask, res);
    return res;
  }

  Z count(final Z mask, final int n) {
    return state(mask, n).mValue;
  }

  private Z search(final int remaining, final int min, final Z mask) {
    Z sum = mAllowed.test(remaining) ? count(mask.setBit(remaining - 1), mSize) : Z.ZERO;
    for (int k = min; 2 * k < remaining; ++k) {
      if (mAllowed.test(k)) {
        sum = sum.add(search(remaining - k, k + 1, mask.setBit(k - 1)));
      }
    }
    return sum;
  }

  protected int size(final int n) {
    return n;
  }

  @Override
  public Z next() {
    mSize = size(++mN);
    return mSize == 0 ? Z.ONE : search(mSize, 1, Z.ZERO);
  }
}
