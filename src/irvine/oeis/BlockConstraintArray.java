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
    DISTINCT_EDGE_SUMS
  }

  private final int mQ;
  private final int[] mChoices;
  private final boolean mUnequal;
  private final boolean mMirror;
  private final boolean mInvert;
  private final boolean mTranspose;
  private final boolean mAny;
  private final boolean mAll;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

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
    super(offset, row, col, -1);
    if (alphabet < 1 || alphabet >= Integer.SIZE) {
      throw new IllegalArgumentException("Invalid alphabet size: " + alphabet);
    }
    mQ = alphabet;
    mUnequal = unequal;
    mChoices = new int[mQ * mQ * mQ];
    boolean any = false;
    boolean all = true;
    for (int a = 0; a < mQ; ++a) {
      for (int b = 0; b < mQ; ++b) {
        for (int c = 0; c < mQ; ++c) {
          for (int d = 0; d < mQ; ++d) {
            if ((!unequal || a != b && a != c && b != d && c != d) && accepts(rule, parameters, a, b, c, d)) {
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
    hasRAM(true);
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

  private static boolean accepts(final Rule rule, final int[] p, final int a, final int b, final int c, final int d) {
    final int value;
    switch (rule) {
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

    private boolean initial(final int row) {
      if (mUnequal) {
        int x = row;
        for (int j = 1; j < mWidth; ++j, x /= mQ) {
          if (x % mQ == x / mQ % mQ) {
            return false;
          }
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
    return mStrips.computeIfAbsent(width, Strip::new).a(height);
  }
}
