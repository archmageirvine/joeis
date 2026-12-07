package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionIntArray;
import irvine.math.z.Z;

/**
 * Counts barred-pattern avoiders by Pudwell's prefix enumeration schemes.
 * @author Gregory Morse
 */
public class BarredPatternPrefixSequence extends Sequence0 {

  /** Proven prefix schemes from EJC 17 (2010), R29. */
  public enum Scheme {
    /** Figure 15: 25[1]34. */
    BARRED_25134(new Rule(0, 0), new Rule(1, 0), new Rule(12, 0), new Rule(21, 1),
      new Rule(123, 2), new Rule(132, 4, 4), new Rule(231, 1)),
    /** Figure 18: 5[1][2]43. */
    BARRED_51243(new Rule(0, 0), new Rule(1, 0), new Rule(12, 1), new Rule(21, 0),
      new Rule(213, 1, 1), new Rule(312, 1, 3), new Rule(321, -1)),
    /** Figure 19: 31[5][4]2. */
    BARRED_31542(new Rule(0, 0), new Rule(1, 0), new Rule(12, 1), new Rule(21, 0),
      new Rule(312, -1), new Rule(213, 0), new Rule(321, 2),
      new Rule(3142, -1), new Rule(2134, 4), new Rule(2143, 3), new Rule(3241, 3)),
    /** Figure 21: [5][4]132. */
    BARRED_54132(new Rule(0, 0), new Rule(1, 0), new Rule(12, 1, 2), new Rule(21, 0),
      new Rule(321, 0), new Rule(312, 2, 2), new Rule(213, 4, 6),
      // In prefix 4213 = d,b,a,c, an unused value between a and c
      // creates a nonextendable 132. The printed gap between c and d
      // would wrongly exclude, for example, 52134.
      new Rule(4321, 4), new Rule(4312, 8), new Rule(4213, 2, 6), new Rule(3214, 1, 14));

    private final Map<Integer, Rule> mRules = new HashMap<>();

    Scheme(final Rule... rules) {
      for (final Rule rule : rules) {
        mRules.put(rule.mPrefix, rule);
      }
    }
  }

  private static final class Rule {
    private final int mPrefix;
    private final int mDelete;
    private final int mForbiddenGaps;

    private Rule(final int prefix, final int delete) {
      this(prefix, delete, 0);
    }

    // Each gap vector in these four schemes is zero or a unit vector.
    // The zero vector alone forbids the whole prefix (delete = -1).
    private Rule(final int prefix, final int delete, final int forbiddenGaps) {
      mPrefix = prefix;
      mDelete = delete;
      mForbiddenGaps = forbiddenGaps;
    }
  }

  private final Scheme mScheme;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param scheme published prefix scheme
   */
  public BarredPatternPrefixSequence(final Scheme scheme) {
    mScheme = scheme;
  }

  private static int pattern(final int[] key) {
    int result = 0;
    for (int j = 1; j < key.length; ++j) {
      int rank = 1;
      for (int k = 1; k < key.length; ++k) {
        if (key[k] < key[j]) {
          ++rank;
        }
      }
      result = 10 * result + rank;
    }
    return result;
  }

  private static int[] delete(final int[] key, final int mask) {
    final int removed = Integer.bitCount(mask);
    final int[] reduced = new int[key.length - removed];
    reduced[0] = key[0] - removed;
    int at = 1;
    for (int j = 1; j < key.length; ++j) {
      if ((mask & (1 << (j - 1))) == 0) {
        int value = key[j];
        for (int k = 1; k < key.length; ++k) {
          if ((mask & (1 << (k - 1))) != 0 && key[k] < key[j]) {
            --value;
          }
        }
        reduced[at++] = value;
      }
    }
    return reduced;
  }

  private final MemoryFunctionIntArray<Z> mCounts = new MemoryFunctionIntArray<>() {
    @Override
    protected Z compute(final int[] key) {
      final int n = key[0];
      final Rule rule = mScheme.mRules.get(pattern(key));
      if (rule.mDelete < 0) {
        return Z.ZERO;
      }
      if (rule.mForbiddenGaps != 0) {
        final int[] ordered = Arrays.copyOfRange(key, 1, key.length + 1);
        ordered[ordered.length - 1] = n + 1;
        Arrays.sort(ordered);
        int last = 0;
        for (int j = 0; j < ordered.length; ++j) {
          if ((rule.mForbiddenGaps & (1 << j)) != 0 && ordered[j] > last + 1) {
            return Z.ZERO;
          }
          last = ordered[j];
        }
      }
      if (n + 1 == key.length) {
        return Z.ONE;
      }
      if (rule.mDelete != 0) {
        return get(delete(key, rule.mDelete));
      }
      final int[] child = Arrays.copyOf(key, key.length + 1);
      Z total = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        boolean used = false;
        for (int j = 1; j < key.length; ++j) {
          used |= key[j] == k;
        }
        if (!used) {
          child[key.length] = k;
          total = total.add(get(child));
        }
      }
      return total;
    }
  };

  @Override
  public Z next() {
    return mCounts.get(new int[] {++mN});
  }
}
