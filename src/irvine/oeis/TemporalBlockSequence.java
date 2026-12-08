package irvine.oeis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import irvine.math.z.Z;
import org.sat4j.core.VecInt;
import org.sat4j.minisat.SolverFactory;
import org.sat4j.specs.ContradictionException;
import org.sat4j.specs.ISolver;
import org.sat4j.specs.TimeoutException;

/**
 * Counts minimal forbidden one-cell temporal words of an elementary cellular automaton.
 * @author Gregory Morse
 */
public class TemporalBlockSequence extends AbstractSequence {
  private static final int PACKED_LIMIT = 21;
  private final int mRule;
  private final int[] mMonomials;
  private long[] mWitnesses = {0, 1};
  private Set<Z> mWords;
  private int mN;
  private int mLength = 1;
  private Z mCount = Z.ZERO;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param rule Wolfram rule number
   */
  protected TemporalBlockSequence(final int offset, final int rule) {
    super(offset);
    if (offset < 1 || rule < 0 || rule > 255) {
      throw new IllegalArgumentException();
    }
    mN = offset - 1;
    mRule = rule;
    final int[] truth = new int[8];
    for (int j = 0; j < truth.length; ++j) {
      truth[j] = rule >>> j & 1;
    }
    for (int bit = 1; bit < 8; bit <<= 1) {
      for (int v = 0; v < 8; ++v) {
        if ((bit & v) != 0) {
          truth[v] ^= truth[v ^ bit];
        }
      }
    }
    mMonomials = new int[(int) Arrays.stream(truth).filter(v -> v != 0).count()];
    int k = 0;
    for (int j = 0; j < 8; ++j) {
      if (truth[j] != 0) {
        mMonomials[k++] = j;
      }
    }
  }

  private int trace(long row, final int n) {
    int word = 0;
    for (int j = n - 1; j >= 0; --j) {
      word = (word << 1) | (int) (row >>> j & 1);
      if (j != 0) {
        final long c = row >>> 1;
        final long l = row >>> 2;
        long next = 0;
        for (final int term : mMonomials) {
          next ^= ((term & 4) == 0 ? -1L : l) & ((term & 2) == 0 ? -1L : c) & ((term & 1) == 0 ? -1L : row);
        }
        row = next;
      }
    }
    return word;
  }

  private Z packed(final int n, final Cone cone) throws TimeoutException {
    final int size = 1 << n;
    final long[] seen = new long[size];
    Arrays.fill(seen, -1);
    final int width = 2 * n - 1;
    for (final long v : mWitnesses) {
      if (v >= 0) {
        for (int b = 0; b < 4; ++b) {
          final long initial = (v << 1) | (b & 1) | ((long) (b >> 1) << (width - 1));
          seen[trace(initial, n)] = initial;
        }
      }
    }
    // Sampled witnesses only avoid SAT calls. Every remaining word with
    // realizable prefix and suffix is decided by the exact cone constraints.
    final Random random = new Random(mRule);
    for (int k = 0; k < Math.min(size * 6L, 1L << 21); ++k) {
      final long initial = random.nextLong() & ((1L << width) - 1);
      seen[trace(initial, n)] = initial;
    }
    final int mask = size / 2 - 1;
    int excluded = 0;
    for (int word = 0; word < size; ++word) {
      if (seen[word] < 0 && mWitnesses[word >>> 1] >= 0 && mWitnesses[word & mask] >= 0) {
        if (cone.realizable(word)) {
          final long initial = cone.initial();
          if (trace(initial, n) != word) {
            throw new IllegalStateException("Invalid cone witness");
          }
          seen[word] = initial;
        } else {
          ++excluded;
        }
      }
    }
    mWitnesses = seen;
    return Z.valueOf(excluded);
  }

  private Z unpacked(final int n, final Cone cone) throws TimeoutException {
    if (mWords == null) {
      mWords = new HashSet<>();
      for (int word = 0; word < mWitnesses.length; ++word) {
        if (mWitnesses[word] >= 0) {
          mWords.add(Z.valueOf(word));
        }
      }
      mWitnesses = null;
    }
    final Set<Z> next = new HashSet<>();
    final Z mask = Z.ONE.shiftLeft(n - 1).subtract(1);
    Z excluded = Z.ZERO;
    for (final Z prefix : mWords) {
      final Z doubled = prefix.multiply2();
      for (int bit = 0; bit < 2; ++bit) {
        final Z word = doubled.add(bit);
        if (mWords.contains(word.and(mask))) {
          if (cone.realizable(word)) {
            next.add(word);
          } else {
            excluded = excluded.add(1);
          }
        }
      }
    }
    mWords = next;
    return excluded;
  }

  @Override
  public Z next() {
    ++mN;
    while (mLength < mN) {
      final int n = mLength + 1;
      try {
        final Cone cone = new Cone(mRule, n);
        try {
          mCount = n <= PACKED_LIMIT ? packed(n, cone) : unpacked(n, cone);
        } finally {
          cone.mSolver.reset();
        }
      } catch (final ContradictionException | TimeoutException e) {
        throw new IllegalStateException(e);
      }
      mLength = n;
    }
    return mCount;
  }

  private static final class Cone {
    private final ISolver mSolver = SolverFactory.newDefault();
    private final int[] mInitial;
    private final int[] mCenter;
    private final int[] mAssumptions;

    private Cone(final int rule, final int length) throws ContradictionException {
      // The first length observations depend on exactly this finite cone.
      // Any finite initial slice extends to a two-sided configuration.
      final int[][] cone = new int[length][];
      mCenter = new int[length];
      mAssumptions = new int[length];
      mSolver.newVar(Math.multiplyExact(length, length));
      int number = 0;
      for (int t = 0; t < length; ++t) {
        cone[t] = new int[2 * (length - t) - 1];
        for (int j = 0; j < cone[t].length; ++j) {
          cone[t][j] = ++number;
        }
        mCenter[t] = cone[t][length - 1 - t];
      }
      mInitial = cone[0];
      for (int t = 1; t < length; ++t) {
        for (int j = 0; j < cone[t].length; ++j) {
          for (int v = 0; v < 8; ++v) {
            mSolver.addClause(new VecInt(new int[] {
              (v & 4) == 0 ? cone[t - 1][j] : -cone[t - 1][j],
              (v & 2) == 0 ? cone[t - 1][j + 1] : -cone[t - 1][j + 1],
              (v & 1) == 0 ? cone[t - 1][j + 2] : -cone[t - 1][j + 2],
              (rule >>> v & 1) == 0 ? -cone[t][j] : cone[t][j]
            }));
          }
        }
      }
    }

    private boolean realizable(final int word) throws TimeoutException {
      for (int j = 0; j < mCenter.length; ++j) {
        mAssumptions[j] = (word >>> (mCenter.length - 1 - j) & 1) == 0 ? -mCenter[j] : mCenter[j];
      }
      return mSolver.isSatisfiable(new VecInt(mAssumptions));
    }

    private boolean realizable(final Z word) throws TimeoutException {
      for (int j = 0; j < mCenter.length; ++j) {
        mAssumptions[j] = word.testBit(mCenter.length - 1 - j) ? mCenter[j] : -mCenter[j];
      }
      return mSolver.isSatisfiable(new VecInt(mAssumptions));
    }

    private long initial() {
      long result = 0;
      for (final int v : mInitial) {
        result = (result << 1) | (mSolver.model(v) ? 1 : 0);
      }
      return result;
    }
  }
}
