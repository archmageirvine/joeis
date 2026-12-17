package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * Counts rectangles over a finite alphabet with the same rule on every 2 by 2 block.
 * @author Gregory Morse
 */
public class BlockConstraintArray extends UpperLeftTriangle {

  /** Local block tests; arguments are the corners in row-major order. */
  public enum Rule {
    /** Absolute difference between the sums on the two diagonals. */
    STRESS,
    /** Absolute difference between diagonal sums exceeds the parameter. */
    STRESS_GT,
    /** Sum of the absolute edge differences. */
    EDGE_ABS,
    /** Sum of the squared edge differences. */
    EDGE_SQUARE,
    /** Sum of the absolute differences over all six pairs. */
    ALL_ABS,
    /** Sum of the squared differences over all six pairs. */
    ALL_SQUARE,
    /** Largest difference is at most the parameter. */
    RANGE_LE,
    /** Sum of the four entries. */
    SUM,
    /** Sum exceeds the parameter. */
    SUM_GT,
    /** Sum is a nonzero multiple of the parameter. */
    SUM_MULTIPLE,
    /** Sum is prime. */
    SUM_PRIME,
    /** At least one diagonal has equal ends. */
    EQUAL_DIAGONAL,
    /** At least one edge has equal ends. */
    EQUAL_EDGE,
    /** Determinant is zero. */
    SINGULAR,
    /** Determinant is nonzero. */
    NONSINGULAR,
    /** Number of distinct values. */
    DISTINCT_VALUES,
    /** Number of distinct clockwise edge differences. */
    DISTINCT_EDGE_DIFFERENCES,
    /** Number of distinct edge sums. */
    DISTINCT_EDGE_SUMS,
    /** Whether the two middle entries in sorted order coincide (1 for yes). */
    EQUAL_MEDIANS,
    /** The two extreme entries sum to the same value as the middle pair. */
    BALANCED_EXTREMES,
    /** Each entry is a sum of two others modulo the parameter. */
    PAIR_SUM_MOD,
    /** One 1 or a pair on an edge, optionally also a pair on the main diagonal. */
    SINGLE_OR_PAIR,
    /** Number of directions around the block with no upward step greater than one. */
    BOUNDED_RISE_DIRECTIONS
  }

  /** Statistics of either diagonal of a 2 by 2 block. */
  public enum DiagonalStatistic {
    /** The smaller of the two ends. */
    MINIMUM,
    /** The larger of the two ends. */
    MAXIMUM,
    /** Sum of the two ends. */
    SUM,
    /** Absolute difference of the two ends. */
    ABSOLUTE_DIFFERENCE;

    private int value(final int a, final int b) {
      switch (this) {
        case MINIMUM:
          return Math.min(a, b);
        case MAXIMUM:
          return Math.max(a, b);
        case SUM:
          return a + b;
        case ABSOLUTE_DIFFERENCE:
        default:
          return Math.abs(a - b);
      }
    }
  }

  @FunctionalInterface
  private interface BlockPredicate {
    boolean accepts(int a, int b, int c, int d);
  }

  private final int mQ;
  private final int[] mChoices;
  private final boolean[] mTopPairs;
  private final boolean mUnequal;
  private final boolean mMirror;
  private final boolean mInvert;
  private final boolean mTranspose;
  private final boolean mAny;
  private final boolean mAll;
  private final Map<Integer, Strip> mStrips = new HashMap<>();
  private final Map<Integer, PackedStrip> mPackedStrips = new HashMap<>();
  private final int[] mPreviousChoices;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param rule local rule
   * @param unequal additionally require horizontally and vertically adjacent cells to differ
   * @param parameters allowed values of the statistic, or the parameter of a comparison rule
   */
  public BlockConstraintArray(final int offset, final int row, final int col,
                              final int alphabet, final Rule rule, final boolean unequal, final int... parameters) {
    this(offset, row, col, alphabet, rule, unequal, false, parameters);
  }

  /**
   * Choose the cell-by-cell transfer when the line compatibility graph is dense.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param rule local rule
   * @param unequal additionally require adjacent cells to differ
   * @param packed use the cell-by-cell transfer
   * @param parameters allowed values of the statistic, or the parameter of a comparison rule
   */
  public BlockConstraintArray(final int offset, final int row, final int col, final int alphabet,
                              final Rule rule, final boolean unequal, final boolean packed, final int... parameters) {
    this(offset, row, col, alphabet, unequal, packed, (a, b, c, d) -> accepts(rule, parameters, a, b, c, d));
  }

  /**
   * Compare the two diagonal statistics in every local block.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param main statistic of the northwest-to-southeast diagonal
   * @param anti statistic of the northeast-to-southwest diagonal
   * @param atLeast whether the main statistic is at least, rather than at most, the other
   * @param packed use the cell-by-cell transfer
   */
  public BlockConstraintArray(final int offset, final int row, final int col, final int alphabet,
                              final DiagonalStatistic main, final DiagonalStatistic anti,
                              final boolean atLeast, final boolean packed) {
    this(offset, row, col, alphabet, false, packed,
      (a, b, c, d) -> atLeast ? main.value(a, d) >= anti.value(b, c) : main.value(a, d) <= anti.value(b, c));
  }

  private BlockConstraintArray(final int offset, final int row, final int col, final int alphabet,
                               final boolean unequal, final boolean packed, final BlockPredicate predicate) {
    super(offset, row, col, -1);
    if (alphabet < 1 || alphabet >= Integer.SIZE) {
      throw new IllegalArgumentException("Invalid alphabet size: " + alphabet);
    }
    mQ = alphabet;
    mUnequal = unequal;
    mTopPairs = new boolean[mQ * mQ];
    mChoices = new int[mQ * mQ * mQ];
    boolean any = false;
    boolean all = true;
    for (int a = 0; a < mQ; ++a) {
      for (int b = 0; b < mQ; ++b) {
        for (int c = 0; c < mQ; ++c) {
          for (int d = 0; d < mQ; ++d) {
            if ((!unequal || a != b && a != c && b != d && c != d) && predicate.accepts(a, b, c, d)) {
              mTopPairs[a * mQ + b] = true;
              mChoices[index(a, b, c)] |= 1 << d;
              any = true;
            } else {
              all = false;
            }
          }
        }
      }
    }
    mAny = any;
    mAll = all;
    boolean mirror = true;
    boolean invert = true;
    boolean transpose = true;
    for (int a = 0; a < mQ; ++a) {
      for (int b = 0; b < mQ; ++b) {
        for (int c = 0; c < mQ; ++c) {
          for (int d = 0; d < mQ; ++d) {
            final boolean ok = ok(a, b, c, d);
            mirror &= ok == ok(b, a, d, c);
            invert &= ok == ok(mQ - 1 - a, mQ - 1 - b, mQ - 1 - c, mQ - 1 - d);
            transpose &= ok == ok(a, c, b, d);
          }
        }
      }
    }
    mMirror = mirror;
    mInvert = invert;
    mTranspose = transpose;
    mPreviousChoices = packed ? previousChoices() : null;
    hasRAM(true);
  }

  private int[] previousChoices() {
    final int[] previous = new int[mChoices.length];
    final int all = (1 << mQ) - 1;
    for (int b = 0; b < mQ; ++b) {
      for (int c = 0; c < mQ; ++c) {
        for (int d = 0; d < mQ; ++d) {
          int mask = 0;
          for (int a = 0; a < mQ; ++a) {
            if (ok(a, b, c, d)) {
              mask |= 1 << a;
            }
          }
          previous[index(b, c, d)] = 2 * Integer.bitCount(mask) > mQ ? Integer.MIN_VALUE | (all ^ mask) : mask;
        }
      }
    }
    return previous;
  }

  private int index(final int a, final int b, final int c) {
    return (a * mQ + b) * mQ + c;
  }

  private boolean ok(final int a, final int b, final int c, final int d) {
    return (mChoices[index(a, b, c)] & (1 << d)) != 0;
  }

  private static int square(final int n) {
    return n * n;
  }

  private static int distinct(final int a, final int b, final int c, final int d) {
    return 1 + (a != b ? 1 : 0) + (a != c && b != c ? 1 : 0)
      + (a != d && b != d && c != d ? 1 : 0);
  }

  private static boolean pairSum(final int mod, final int target, final int a, final int b, final int c) {
    return (a + b) % mod == target || (a + c) % mod == target || (b + c) % mod == target;
  }

  private static boolean accepts(final Rule rule, final int[] p, final int a, final int b, final int c, final int d) {
    final int value;
    switch (rule) {
      case EQUAL_MEDIANS:
        final int lo = Math.min(Math.max(a, b), Math.max(c, d));
        final int hi = Math.max(Math.min(a, b), Math.min(c, d));
        value = lo == hi ? 1 : 0;
        break;
      case BALANCED_EXTREMES:
        return 2 * (Math.min(Math.min(a, b), Math.min(c, d)) + Math.max(Math.max(a, b), Math.max(c, d))) == a + b + c + d;
      case PAIR_SUM_MOD:
        return pairSum(p[0], a, b, c, d) && pairSum(p[0], b, a, c, d)
          && pairSum(p[0], c, a, b, d) && pairSum(p[0], d, a, b, c);
      case BOUNDED_RISE_DIRECTIONS:
        final boolean clockwise = b - a <= 1 && d - b <= 1 && c - d <= 1 && a - c <= 1;
        final boolean reverse = c - a <= 1 && d - c <= 1 && b - d <= 1 && a - b <= 1;
        value = (clockwise ? 1 : 0) + (reverse ? 1 : 0);
        break;
      case SINGLE_OR_PAIR:
        final int ones = a + b + c + d;
        return ones == 1 || (ones == 2 && b * c == 0 && (p[0] != 0 || a * d == 0));
      case STRESS:
        value = Math.abs(a + d - b - c);
        break;
      case STRESS_GT:
        return Math.abs(a + d - b - c) > p[0];
      case EDGE_ABS:
        value = Math.abs(a - b) + Math.abs(a - c) + Math.abs(b - d) + Math.abs(c - d);
        break;
      case EDGE_SQUARE:
        value = square(a - b) + square(a - c) + square(b - d) + square(c - d);
        break;
      case ALL_ABS:
        value = Math.abs(a - b) + Math.abs(a - c) + Math.abs(a - d) + Math.abs(b - c) + Math.abs(b - d) + Math.abs(c - d);
        break;
      case ALL_SQUARE:
        value = square(a - b) + square(a - c) + square(a - d) + square(b - c) + square(b - d) + square(c - d);
        break;
      case RANGE_LE:
        return Math.max(Math.max(a, b), Math.max(c, d)) - Math.min(Math.min(a, b), Math.min(c, d)) <= p[0];
      case SUM:
        value = a + b + c + d;
        break;
      case SUM_GT:
        return a + b + c + d > p[0];
      case SUM_MULTIPLE:
        final int sum = a + b + c + d;
        return sum != 0 && sum % p[0] == 0;
      case SUM_PRIME:
        return Z.valueOf(a + b + c + d).isPrime();
      case EQUAL_DIAGONAL:
        return a == d || b == c;
      case EQUAL_EDGE:
        return a == b || a == c || b == d || c == d;
      case SINGULAR:
        return a * d == b * c;
      case NONSINGULAR:
        return a * d != b * c;
      case DISTINCT_VALUES:
        value = distinct(a, b, c, d);
        break;
      case DISTINCT_EDGE_DIFFERENCES:
        value = distinct(b - a, d - b, c - d, a - c);
        break;
      case DISTINCT_EDGE_SUMS:
        value = distinct(a + b, b + d, d + c, c + a);
        break;
      default:
        throw new UnsupportedOperationException();
    }
    for (final int n : p) {
      if (value == n) {
        return true;
      }
    }
    return false;
  }

  private static void addWeight(final Z[] vector, final int index, final Z count) {
    vector[index] = vector[index] == null ? count : vector[index].add(count);
  }

  private final class PackedStrip extends MemorySequence {
    private final int mWidth;
    private final int mSize;
    private Z[] mRows;

    private PackedStrip(final int width) {
      super(1);
      mWidth = width;
      mSize = Z.valueOf(mQ).pow(width).intValueExact();
    }

    private Z[] initial() {
      final Z[] counts = new Z[mSize];
      outer:
      for (int word = 0; word < mSize; ++word) {
        if (mUnequal) {
          int x = word;
          for (int j = 1; j < mWidth; ++j, x /= mQ) {
            if (x % mQ == x / mQ % mQ) {
              continue outer;
            }
          }
        }
        counts[word] = Z.ONE;
      }
      return counts;
    }

    private Z select(final Z[] column, final int base, int mask) {
      Z total = null;
      while (mask != 0) {
        final Z value = column[base + Integer.numberOfTrailingZeros(mask)];
        if (value != null) {
          total = total == null ? value : total.add(value);
        }
        mask &= mask - 1;
      }
      return total;
    }

    private Z[] advance() {
      // The line encodes a new prefix followed by an old suffix. The
      // extra digit is the last removed symbol of the old line.
      final Z[] states = new Z[Math.multiplyExact(mSize, mQ)];
      for (int word = 0; word < mSize; ++word) {
        final int old = word % mQ;
        for (int digit = 0; digit < mQ; ++digit) {
          if (!mUnequal || old != digit) {
            states[(word - old + digit) * mQ + old] = mRows[word];
          }
        }
      }
      final int all = (1 << mQ) - 1;
      final Z[] copy = new Z[mQ * mQ];
      int stride = mQ;
      for (int i = 1; i < mWidth; ++i, stride *= mQ) {
        final int block = stride * mQ;
        for (int upper = 0; upper < mSize; upper += block) {
          for (int lower = 0; lower < stride; ++lower) {
            final int c = lower / (stride / mQ);
            final int start = upper + lower;
            for (int b = 0; b < mQ; ++b) {
              System.arraycopy(states, (start + b * stride) * mQ, copy, b * mQ, mQ);
            }
            for (int b = 0; b < mQ; ++b) {
              final int base = b * mQ;
              final Z total = select(copy, base, all);
              for (int d = 0; d < mQ; ++d) {
                final int choice = mPreviousChoices[index(b, c, d)];
                final Z allowed;
                if (total == null) {
                  allowed = null;
                } else if (choice >= 0) {
                  allowed = choice == all ? total : select(copy, base, choice);
                } else {
                  final Z removed = select(copy, base, choice & Integer.MAX_VALUE);
                  allowed = removed == null ? total : total.subtract(removed);
                }
                states[(start + d * stride) * mQ + b] = allowed == null || allowed.isZero() ? null : allowed;
              }
            }
          }
        }
      }
      final Z[] next = new Z[mSize];
      for (int word = 0; word < mSize; ++word) {
        next[word] = select(states, word * mQ, all);
      }
      return next;
    }

    @Override
    protected Z computeNext() {
      mRows = mRows == null ? initial() : advance();
      Z total = Z.ZERO;
      for (final Z value : mRows) {
        if (value != null) {
          total = total.add(value);
        }
      }
      return total;
    }
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final int mSize;
    private final int[] mOrbits;
    private final int[][] mFollowers;
    private Z[] mRows;

    private Strip(final int width) {
      super(1);
      mWidth = width;
      mSize = Z.valueOf(mQ).pow(width).intValueExact();
      mOrbits = new int[mSize];
      mFollowers = new int[mSize][];
      for (int row = 0; row < mSize; ++row) {
        int best = mInvert ? Math.min(row, mSize - 1 - row) : row;
        if (mMirror) {
          int reverse = 0;
          int k = row;
          for (int j = 0; j < mWidth; ++j, k /= mQ) {
            reverse = reverse * mQ + k % mQ;
          }
          best = Math.min(best, mInvert ? Math.min(reverse, mSize - 1 - reverse) : reverse);
        }
        mOrbits[row] = best;
      }
    }

    // One-row rectangles are handled directly in matrixElement. Each
    // adjacent pair in a longer strip must admit at least one block below.
    private boolean initial(final int row) {
      int x = row;
      for (int j = 1; j < mWidth; ++j, x /= mQ) {
        if (!mTopPairs[(x % mQ) * mQ + x / mQ % mQ]) {
          return false;
        }
      }
      return true;
    }

    // The top row is consumed one digit at a time, next to the newly built row.
    private int extend(final DynamicIntArray list, final int len, final int top, final int previous,
                       final int bottom, final int place, final int left) {
      if (left == 0) {
        list.set(len, mOrbits[bottom]);
        return len + 1;
      }
      int choices = mChoices[index(top % mQ, top / mQ % mQ, previous)];
      int size = len;
      while (choices != 0) {
        final int d = Integer.numberOfTrailingZeros(choices);
        choices &= choices - 1;
        size = extend(list, size, top / mQ, d, bottom + place * d, place * mQ, left - 1);
      }
      return size;
    }

    private int[] followers(final int row, final DynamicIntArray scratch) {
      int n = 0;
      for (int b = 0; b < mQ; ++b) {
        if (!mUnequal || b != row % mQ) {
          n = extend(scratch, n, row, b, b, mQ, mWidth - 1);
        }
      }
      final int[] neighbors = new int[n];
      for (int k = 0; k < n; ++k) {
        neighbors[k] = scratch.get(k);
      }
      return neighbors;
    }

    @Override
    protected Z computeNext() {
      final Z[] next = new Z[mSize];
      if (mRows == null) {
        for (int row = 0; row < mSize; ++row) {
          if (initial(row)) {
            addWeight(next, mOrbits[row], Z.ONE);
          }
        }
      } else {
        final DynamicIntArray scratch = new DynamicIntArray();
        for (int row = 0; row < mSize; ++row) {
          if (mRows[row] != null) {
            if (mFollowers[row] == null) {
              mFollowers[row] = followers(row, scratch);
            }
            for (final int to : mFollowers[row]) {
              addWeight(next, to, mRows[row]);
            }
          }
        }
      }
      mRows = next;
      Z total = Z.ZERO;
      for (final Z n : next) {
        if (n != null) {
          total = total.add(n);
        }
      }
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 1 || k == 1) {
      return Z.valueOf(mQ).multiply(Z.valueOf(mUnequal ? mQ - 1 : mQ).pow(Math.max(n, k) - 1));
    }
    if (!mAny) {
      return Z.ZERO;
    }
    if (mAll) {
      return Z.valueOf(mQ).pow((long) n * k);
    }
    final int width = mTranspose ? Math.min(n, k) : k;
    final int height = mTranspose ? Math.max(n, k) : n;
    return mPreviousChoices == null ? mStrips.computeIfAbsent(width, Strip::new).a(height)
      : mPackedStrips.computeIfAbsent(width, PackedStrip::new).a(height);
  }
}
