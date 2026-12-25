package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Ranking and projections of towers with bases 2 and 3.
 * @author Gregory Morse
 */
public class BinaryPowerTowers extends Sequence1 {
  /** Projection or predicate of the ranked tower. */
  protected enum Mode {
    /** Concatenated digits. */
    DIGITS,
    /** Height. */
    HEIGHT,
    /** Number of twos. */
    COUNT_TWO,
    /** Number of threes. */
    COUNT_THREE,
    /** Rank after reversal. */
    REVERSE,
    /** Rank after complementing. */
    COMPLEMENT,
    /** Ranks of palindromes. */
    PALINDROME,
    /** Ranks ending in 2. */
    END_TWO,
    /** Ranks ending in 3. */
    END_THREE,
    /** Ranks with a majority of twos. */
    MAJORITY_TWO,
    /** Ranks with the same number of twos and threes. */
    BALANCED,
    /** Ranks with a majority of threes. */
    MAJORITY_THREE
  }

  /** Properties defining the rows of the corresponding rank arrays. */
  public enum Row {
    /** Number of twos. */
    COUNT_TWO,
    /** Number of threes. */
    COUNT_THREE,
    /** Initial run of twos. */
    INITIAL_TWO,
    /** Initial run of threes. */
    INITIAL_THREE,
    /** Longest run of either digit. */
    MAX_RUN
  }

  private static final long SMALL_EXPONENT = 27;
  private static final List<String> SEEDS = seeds();
  private static final Z SEED_COUNT = Z.valueOf(SEEDS.size());
  private final Mode mMode;
  private final PriorityQueue<Z> mPalindromes = new PriorityQueue<>();
  private int mNextHeight = 1;
  private String mDigits = "";
  private int mPosition = 0;
  private Z mRank = Z.ZERO;

  /**
   * Choose an output mode.
   * @param mode projection or filter
   */
  protected BinaryPowerTowers(final Mode mode) {
    mMode = mode;
  }

  private static List<String> seeds() {
    final TreeMap<Long, String> sorted = new TreeMap<>();
    sorted.put(2L, "2");
    sorted.put(3L, "3");
    for (Long key = sorted.firstKey(); key <= SMALL_EXPONENT; key = sorted.higherKey(key)) {
      long three = 1;
      for (long j = 0; j < key; ++j) {
        three *= 3;
      }
      sorted.put(1L << key, "2" + sorted.get(key));
      sorted.put(three, "3" + sorted.get(key));
    }
    return new ArrayList<>(sorted.values());
  }

  private static int digit(final char c) {
    return c - '1';
  }

  private static Z rank(final String word) {
    Z result;
    int start = 0;
    // Outside the finite seed block, unequal suffixes differ by a factor
    // of at least two in value. Thus they order both choices of new base.
    while (true) {
      final int k = SEEDS.indexOf(word.substring(start));
      if (k >= 0) {
        result = Z.valueOf(k + 1);
        break;
      }
      ++start;
    }
    while (start > 0) {
      result = result.multiply2().add(digit(word.charAt(--start)));
    }
    return result;
  }

  private static String at(Z index) {
    final StringBuilder word = new StringBuilder();
    while (index.compareTo(SEED_COUNT) > 0) {
      final boolean two = index.isOdd();
      word.append(two ? '2' : '3');
      index = index.subtract(two ? 1 : 2).divide2();
    }
    return word.append(SEEDS.get(index.intValueExact() - 1)).toString();
  }

  private static String reverse(final String word) {
    return new StringBuilder(word).reverse().toString();
  }

  private static String complement(final String word) {
    final StringBuilder out = new StringBuilder();
    for (int j = 0; j < word.length(); ++j) {
      out.append(word.charAt(j) == '2' ? '3' : '2');
    }
    return out.toString();
  }

  private static int twos(final String word) {
    int sum = 0;
    for (int j = 0; j < word.length(); ++j) {
      if (word.charAt(j) == '2') {
        ++sum;
      }
    }
    return sum;
  }

  private static int initial(final String word, final char digit) {
    int run = 0;
    while (run < word.length() && word.charAt(run) == digit) {
      ++run;
    }
    return run;
  }

  private static int maxRun(final String word) {
    int best = 1;
    int run = 1;
    for (int j = 1; j < word.length(); ++j) {
      run = word.charAt(j) == word.charAt(j - 1) ? run + 1 : 1;
      best = Math.max(best, run);
    }
    return best;
  }

  /**
   * Return the column-th rank in a row of a property array.
   * @param row property value
   * @param column one-based rank within that property
   * @param property row property
   * @return tower rank
   */
  public static Z rankAt(final int row, final int column, final Row property) {
    Z r = rank((property == Row.COUNT_THREE || property == Row.INITIAL_THREE ? "3" : "2").repeat(row));
    int seen = 0;
    while (true) {
      final String word = at(r);
      final int value;
      switch (property) {
        case COUNT_TWO:
          value = twos(word);
          break;
        case COUNT_THREE:
          value = word.length() - twos(word);
          break;
        case INITIAL_TWO:
          value = initial(word, '2');
          break;
        case INITIAL_THREE:
          value = initial(word, '3');
          break;
        default:
          value = maxRun(word);
          break;
      }
      if (value == row && ++seen == column) {
        return r;
      }
      r = r.add(1);
    }
  }

  private void addPalindromes(final String head, final int height) {
    if (head.length() == (height + 1) / 2) {
      mPalindromes.add(rank(head + reverse(head.substring(0, height / 2))));
    } else {
      addPalindromes(head + '2', height);
      addPalindromes(head + '3', height);
    }
  }

  @Override
  public Z next() {
    if (mMode == Mode.PALINDROME) {
      while (mPalindromes.isEmpty() || rank("2".repeat(mNextHeight)).compareTo(mPalindromes.peek()) < 0) {
        addPalindromes("", mNextHeight++);
      }
      return mPalindromes.remove();
    }
    if (mMode == Mode.DIGITS && mPosition < mDigits.length()) {
      return Z.valueOf(mDigits.charAt(mPosition++) - '0');
    }
    while (true) {
      mRank = mRank.add(1);
      final String word = at(mRank);
      switch (mMode) {
        case DIGITS:
          mDigits = word;
          mPosition = 1;
          return Z.valueOf(word.charAt(0) - '0');
        case HEIGHT:
          return Z.valueOf(word.length());
        case COUNT_TWO:
          return Z.valueOf(twos(word));
        case COUNT_THREE:
          return Z.valueOf(word.length() - twos(word));
        case REVERSE:
          return rank(reverse(word));
        case COMPLEMENT:
          return rank(complement(word));
        case END_TWO:
        case END_THREE:
          if (word.charAt(word.length() - 1) == (mMode == Mode.END_TWO ? '2' : '3')) {
            return mRank;
          }
          break;
        default:
          final int cmp = 2 * twos(word) - word.length();
          if (mMode == Mode.MAJORITY_TWO && cmp > 0 || mMode == Mode.BALANCED && cmp == 0
            || mMode == Mode.MAJORITY_THREE && cmp < 0) {
            return mRank;
          }
          break;
      }
    }
  }
}
