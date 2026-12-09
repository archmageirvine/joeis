package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts modular digit arrays in the subgroup spanned by differences of admissible rows.
 * @author Gregory Morse
 */
public class SubgroupModularLineArray extends SpectralModularLineArray {

  private static final int MAX_TRANSITIONS = 600000;
  private final int mAlphabet;
  private final int mBase;
  private final Rule mRows;
  private final Rule mColumns;
  private final Map<Integer, Optional<Strip>> mForward = new HashMap<>();
  private final Map<Integer, Optional<Strip>> mReverse = new HashMap<>();

  static final class Rule {
    private final int mModulus;
    private final int mTarget;
    private final boolean mEqual;

    Rule(final int modulus, final int target, final boolean equal) {
      mModulus = modulus;
      mTarget = target;
      mEqual = equal;
    }

    private boolean accepts(final int residue) {
      return (residue == mTarget) == mEqual;
    }
  }

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of digits starting with zero
   * @param base positional base
   * @param rowMod row modulus
   * @param rowResidue required or excluded row residue
   * @param rowEqual whether the row residue is required
   * @param colMod column modulus
   * @param colResidue required or excluded column residue
   * @param colEqual whether the column residue is required
   */
  public SubgroupModularLineArray(final int offset, final int row, final int col, final int alphabet, final int base,
                                 final int rowMod, final int rowResidue, final boolean rowEqual,
                                 final int colMod, final int colResidue, final boolean colEqual) {
    super(offset, row, col, alphabet, base, rowMod, rowResidue, rowEqual, colMod, colResidue, colEqual);
    mAlphabet = alphabet;
    mBase = base;
    mRows = new Rule(rowMod, rowResidue, rowEqual);
    mColumns = new Rule(colMod, colResidue, colEqual);
  }

  // Packed vectors use at most ten base-32 digits; all operations are digitwise.
  private static long plus(final long x, final long y, final int scale, final int mod) {
    long a = x;
    long b = y;
    long place = 1;
    long sum = 0;
    while (a != 0 || b != 0) {
      sum += ((a % mod + scale * (b % mod)) % mod) * place;
      a /= mod;
      b /= mod;
      place *= mod;
    }
    return sum;
  }

  private static void rows(final int width, final int alphabet, final int base, final Rule row, final int mod,
                           final int residue, final long word, final List<Long> out) {
    if (width == 0) {
      if (row.accepts(residue)) {
        out.add(word);
      }
      return;
    }
    for (int d = 0; d < alphabet; ++d) {
      rows(width - 1, alphabet, base, row, mod, (int) (((long) base * residue + d) % row.mModulus),
        mod * word + d % mod, out);
    }
  }

  static Optional<Strip> plan(final int width, final int alphabet, final int base, final Rule row, final Rule col) {
    final int mod = col.mModulus;
    if (width < 4 || width > 10 || mod < 2 || mod > 32 || Math.pow(alphabet, width) > 4096) {
      return Optional.empty();
    }
    final List<Long> words = new ArrayList<>();
    rows(width, alphabet, base, row, mod, 0, 0, words);
    final long reference = words.isEmpty() ? 0 : words.get(0);
    final Map<Long, Integer> differences = new HashMap<>();
    for (final long r : words) {
      differences.merge(plus(r, reference, mod - 1, mod), 1, Integer::sum);
    }
    final List<Long> states = new ArrayList<>();
    final Map<Long, Integer> indices = new HashMap<>();
    states.add(0L);
    indices.put(0L, 0);
    final int limit = Math.min(65536, Math.min(MAX_TRANSITIONS / Math.max(1, differences.size()),
      (int) (Math.pow(mod, width) / 4)));
    for (final long delta : differences.keySet()) {
      final int previous = states.size();
      // Adjoin the successive distinct cosets of the old subgroup.
      for (long shift = delta; !indices.containsKey(shift); shift = plus(shift, delta, 1, mod)) {
        if (states.size() + previous > limit) {
          return Optional.empty();
        }
        for (int j = 0; j < previous; ++j) {
          final long next = plus(states.get(j), shift, 1, mod);
          indices.put(next, states.size());
          states.add(next);
        }
      }
    }
    return Optional.of(new Strip(width, base, col, reference, differences, states, indices));
  }

  static final class Strip extends MemorySequence {
    private final int mWidth;
    private final int mBase;
    private final Rule mCol;
    private final long mReference;
    private final List<Long> mStates;
    private final Map<Long, Integer> mIndices;
    private final int[][] mNext;
    private final int[] mWeights;
    private final long mTarget;
    private Z[] mCounts;
    private int mShift = 0;

    private Strip(final int width, final int base, final Rule col, final long reference, final Map<Long, Integer> differences,
                  final List<Long> states, final Map<Long, Integer> indices) {
      super(1);
      mWidth = width;
      mBase = base % col.mModulus;
      mCol = col;
      mReference = reference;
      mStates = states;
      mIndices = indices;
      mNext = new int[differences.size()][states.size()];
      mWeights = new int[differences.size()];
      int t = 0;
      for (final Map.Entry<Long, Integer> entry : differences.entrySet()) {
        mWeights[t] = entry.getValue();
        for (int j = 0; j < states.size(); ++j) {
          mNext[t][j] = indices.get(plus(entry.getKey(), states.get(j), mBase, col.mModulus));
        }
        ++t;
      }
      long target = 0;
      for (int j = 0; j < width; ++j) {
        target = col.mModulus * target + col.mTarget;
      }
      mTarget = target;
      mCounts = new Z[states.size()];
      mCounts[0] = Z.ONE;
    }

    private long cost(final int height) {
      return (long) height * mStates.size() * mWeights.length;
    }

    @Override
    protected Z computeNext() {
      final Z[] next = new Z[mCounts.length];
      for (int k = 0; k < mNext.length; ++k) {
        for (int j = 0; j < mCounts.length; ++j) {
          final Z count = mCounts[j];
          if (count != null) {
            final int i = mNext[k][j];
            final Z contribution = mWeights[k] == 1 ? count : count.multiply(mWeights[k]);
            next[i] = next[i] == null ? contribution : next[i].add(contribution);
          }
        }
      }
      mCounts = next;
      final int mod = mCol.mModulus;
      mShift = (mBase * mShift + 1) % mod;
      if (mCol.mEqual) {
        final Integer i = mIndices.get(plus(mTarget, mReference, (mod - mShift) % mod, mod));
        return i == null || next[i] == null ? Z.ZERO : next[i];
      }
      Z total = Z.ZERO;
      for (int j = 0; j < next.length; ++j) {
        if (next[j] != null && admissible(plus(mStates.get(j), mReference, mShift, mod))) {
          total = total.add(next[j]);
        }
      }
      return total;
    }

    private boolean admissible(final long state) {
      long value = state;
      for (int j = 0; j < mWidth; ++j) {
        if (!mCol.accepts((int) (value % mCol.mModulus))) {
          return false;
        }
        value /= mCol.mModulus;
      }
      return true;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n >= 4 && k >= 4 && Math.min(k * Math.log(mColumns.mModulus) + Math.log(mRows.mModulus),
      n * Math.log(mRows.mModulus) + Math.log(mColumns.mModulus)) > Math.log(262144)) {
      final Optional<Strip> forward = mForward.computeIfAbsent(k, w -> plan(w, mAlphabet, mBase, mRows, mColumns));
      final Optional<Strip> reverse = mReverse.computeIfAbsent(n, w -> plan(w, mAlphabet, mBase, mColumns, mRows));
      if (forward.isPresent() && (!reverse.isPresent() || forward.get().cost(n) <= reverse.get().cost(k))) {
        return forward.get().a(n);
      }
      if (reverse.isPresent()) {
        return reverse.get().a(k);
      }
    }
    return super.matrixElement(n, k);
  }
}
