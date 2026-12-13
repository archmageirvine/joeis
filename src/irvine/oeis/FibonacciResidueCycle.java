package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Counts and searches the exact cycle of Fibonacci residues.
 * @author Gregory Morse
 */
public final class FibonacciResidueCycle {

  private final long mModulus;
  private long mA = 0;
  private long mB;

  private FibonacciResidueCycle(final long modulus) {
    mModulus = modulus;
    mB = 1 % modulus;
  }

  private long take() {
    final long value = mA;
    final long gap = mModulus - mB;
    mA = mB;
    mB = value >= gap ? value - gap : value + mB;
    return value;
  }

  private boolean atStart() {
    return mA == 0 && mB == 1 % mModulus;
  }

  /**
   * Find the first positive forward shift with the same residue as F(n).
   * @param n positive index and modulus
   * @return the least shift
   */
  public static Z returnDistance(final long n) {
    final FibonacciResidueCycle cycle = new FibonacciResidueCycle(n);
    final Z modulus = Z.valueOf(n);
    cycle.mA = QuadraticFibonacci.residue(1, modulus, modulus).longValueExact();
    cycle.mB = QuadraticFibonacci.residue(1, modulus.add(1), modulus).longValueExact();
    final long target = cycle.take();
    long k = 1;
    while (cycle.take() != target) {
      ++k;
    }
    return Z.valueOf(k);
  }

  /**
   * Find the first k at which F(k-1)+c is divisible by n.
   * @param n positive modulus
   * @param c constant to add
   * @param start starting index k (1 or 2)
   * @return the least k, or zero when absent
   */
  public static Z firstHit(final long n, final long c, final int start) {
    final FibonacciResidueCycle cycle = new FibonacciResidueCycle(n);
    if (start == 2) {
      cycle.take();
    }
    final long a = cycle.mA;
    final long b = cycle.mB;
    final long target = Math.floorMod(-c, n);
    long k = start;
    do {
      if (cycle.take() == target) {
        return Z.valueOf(k);
      }
      ++k;
    } while (cycle.mA != a || cycle.mB != b);
    return Z.ZERO;
  }

  /**
   * Count occurrences of n-1 during one period.
   * @param n positive modulus
   * @return the number of occurrences
   */
  public static Z largestCount(final long n) {
    final FibonacciResidueCycle cycle = new FibonacciResidueCycle(n);
    long count = 0;
    do {
      if (cycle.take() == n - 1) {
        ++count;
      }
    } while (!cycle.atStart());
    return Z.valueOf(count);
  }

  /**
   * Find the shortest prefix that contains all residues attained.
   * @param n positive modulus
   * @return the prefix length
   */
  public static Z prefixLength(final long n) {
    final FibonacciResidueCycle cycle = new FibonacciResidueCycle(n);
    final BitSet found = new BitSet();
    long position = 1;
    long end = 0;
    do {
      final int x = Math.toIntExact(cycle.take());
      if (!found.get(x)) {
        found.set(x);
        end = position;
      }
      ++position;
    } while (!cycle.atStart());
    return Z.valueOf(end);
  }

  private static int primitiveLength(final long[] gaps) {
    final int[] prefix = new int[gaps.length];
    for (int k = 1; k < gaps.length; ++k) {
      int p = prefix[k - 1];
      while (p > 0 && gaps[k] != gaps[p]) {
        p = prefix[p - 1];
      }
      prefix[k] = gaps[k] == gaps[p] ? p + 1 : 0;
    }
    final int length = gaps.length - prefix[gaps.length - 1];
    return gaps.length % length == 0 ? length : gaps.length;
  }

  /**
   * Find the primitive gap period of k with F(k) congruent to k modulo n.
   * @param n positive modulus
   * @return the number of gaps in the primitive cycle
   */
  public static Z fixedResidueGapCycle(final long n) {
    final long period = QuadraticFibonacci.period(1, Z.valueOf(n)).longValueExact();
    final long g = Functions.GCD.l(n, period);
    final long h = n / g;
    final long inverse = h == 1 ? 0 : Z.valueOf(period / g).modInverse(Z.valueOf(h)).longValueExact();
    final FibonacciResidueCycle cycle = new FibonacciResidueCycle(n);
    long[] points = new long[16];
    int size = 0;
    for (long i = 0; i < period; ++i) {
      final long delta = cycle.take() - i;
      if (delta % g == 0) {
        // k=i (mod period), k=F(i) (mod n).
        final long d = Math.floorMod(delta / g, h);
        final long mul = d <= Long.MAX_VALUE / Math.max(1, inverse)
          ? d * inverse % h : Z.valueOf(d).multiply(inverse).mod(h);
        if (size == points.length) {
          points = Arrays.copyOf(points, 2 * points.length);
        }
        points[size++] = Math.addExact(i, Math.multiplyExact(period, mul));
      }
    }
    Arrays.sort(points, 0, size);
    final long[] gaps = new long[size];
    for (int k = 1; k < size; ++k) {
      gaps[k - 1] = points[k] - points[k - 1];
    }
    gaps[size - 1] = Math.multiplyExact(period, h) - points[size - 1] + points[0];
    return Z.valueOf(primitiveLength(gaps));
  }

  /** Contents of a flattened row. */
  public enum Row {
    /** Residues in the order that they occur. */
    PERIOD,
    /** Frequencies of all possible residues, starting at zero. */
    FREQUENCIES,
    /** Sorted residues attained at least once. */
    RESIDUES
  }

  /** Rows of the table indexed by the modulus. */
  public static class Table extends Sequence1 {
    private final Row mKind;
    private int mN = 0;
    private int mIndex = 0;
    private Z[] mRow = new Z[0];

    /**
     * Construct the table.
     * @param kind row contents
     */
    protected Table(final Row kind) {
      mKind = kind;
    }

    private Z[] row(final int n) {
      final FibonacciResidueCycle cycle = new FibonacciResidueCycle(n);
      if (mKind == Row.PERIOD) {
        final List<Z> result = new ArrayList<>();
        do {
          result.add(Z.valueOf(cycle.take()));
        } while (!cycle.atStart());
        return result.toArray(new Z[0]);
      }
      final long[] counts = new long[n];
      do {
        ++counts[(int) cycle.take()];
      } while (!cycle.atStart());
      if (mKind == Row.FREQUENCIES) {
        return ZUtils.toZ(counts);
      }
      final List<Z> result = new ArrayList<>();
      for (int k = 0; k < counts.length; ++k) {
        if (counts[k] != 0) {
          result.add(Z.valueOf(k));
        }
      }
      return result.toArray(new Z[0]);
    }

    @Override
    public Z next() {
      if (mIndex == mRow.length) {
        mRow = row(++mN);
        mIndex = 0;
      }
      return mRow[mIndex++];
    }
  }
}
