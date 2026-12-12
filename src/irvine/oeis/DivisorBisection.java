package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.FactorUtils;
import irvine.factor.util.InfinitaryAliquotSequence;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001694;
import irvine.oeis.a005.A005117;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts or detects equal-sum partitions of selected sets of divisors.
 * @author Gregory Morse
 */
public final class DivisorBisection {

  /** Divisors available for the bisection. */
  public enum Kind {
    /** All divisors. */
    ORDINARY,
    /** Divisors other than the number itself. */
    PROPER,
    /** Unitary divisors. */
    UNITARY,
    /** Proper unitary divisors. */
    UNITARY_PROPER,
    /** Nonunitary divisors. */
    NONUNITARY,
    /** Bi-unitary divisors. */
    BIUNITARY,
    /** Infinitary divisors. */
    INFINITARY,
    /** Exponential divisors. */
    EXPONENTIAL,
    /** Exponential unitary divisors. */
    EXPONENTIAL_UNITARY,
    /** Divisors with the same prime support. */
    COREFUL
  }

  private DivisorBisection() { }

  private static long[] exponential(final FactorSequence fs, final boolean unitary) {
    List<Long> parts = List.of(1L);
    for (final Z p : fs.toZArray()) {
      final List<Long> next = new ArrayList<>();
      final int exponent = fs.getExponent(p);
      // Remove the common radical from every exponential divisor.
      long power = 1;
      for (int e = 1; e <= exponent; ++e) {
        if (exponent % e == 0 && (!unitary || Functions.GCD.i(e, exponent / e) == 1)) {
          for (final long d : parts) {
            next.add(d * power);
          }
        }
        if (e < exponent) {
          power *= p.longValueExact();
        }
      }
      parts = next;
    }
    return parts.stream().mapToLong(Long::longValue).sorted().toArray();
  }

  private static long[] weights(final long n, final Kind kind) {
    switch (kind) {
      case UNITARY:
      case UNITARY_PROPER:
        final List<Z> unitary = FactorUtils.unitaryDivisors(n);
        return unitary.subList(0, unitary.size() - (kind == Kind.UNITARY_PROPER ? 1 : 0))
          .stream().mapToLong(Z::longValueExact).toArray();
      case BIUNITARY:
        return FactorUtils.biunitaryDivisors(n).stream().mapToLong(Long::longValue).toArray();
      case INFINITARY:
        return InfinitaryAliquotSequence.infinitaryDivisors(Jaguar.factor(n)).stream().mapToLong(Z::longValueExact).sorted().toArray();
      case EXPONENTIAL:
      case EXPONENTIAL_UNITARY:
        return exponential(Jaguar.factor(n), kind == Kind.EXPONENTIAL_UNITARY);
      case COREFUL:
        final FactorSequence core = Jaguar.factor(n);
        long radical = 1;
        for (final Z p : core.toZArray()) {
          radical *= p.longValueExact();
        }
        final long rad = radical;
        return Arrays.stream(ZUtils.toLong(core.divisorsSorted())).filter(d -> d % rad == 0).map(d -> d / rad).toArray();
      case NONUNITARY:
        return nonunitary(n, Jaguar.factor(n));
      default:
        final long[] d = ZUtils.toLong(Jaguar.factor(n).divisorsSorted());
        return kind == Kind.PROPER ? Arrays.copyOf(d, d.length - 1) : d;
    }
  }

  private static long[] nonunitary(final long n, final FactorSequence fs) {
    return Arrays.stream(ZUtils.toLong(fs.divisorsSorted())).filter(k -> Functions.GCD.l(k, n / k) > 1).toArray();
  }

  private static final class Sums {
    private final long[] mParts;
    private final long[] mPrefix;

    private Sums(final long[] parts) {
      mParts = parts;
      mPrefix = new long[parts.length + 1];
      for (int k = 0; k < parts.length; ++k) {
        mPrefix[k + 1] = Math.addExact(mPrefix[k], parts[k]);
      }
    }

    // Choose from the first length candidates. A limit is an exact
    // saturation bound for predicates that only distinguish small counts.
    private Z subsets(final int length, final long target, final int size, final Z limit) {
      if (target == 0) {
        return size <= 0 ? Z.ONE : Z.ZERO;
      }
      if (target < 0 || target > mPrefix[length] || size == 0 || size > length
          || size > 0 && (mPrefix[size] > target || mPrefix[length] - mPrefix[length - size] < target)) {
        return Z.ZERO;
      }
      final long d = mParts[length - 1];
      final Z take = d <= target ? subsets(length - 1, target - d, size < 0 ? -1 : size - 1, limit) : Z.ZERO;
      if (limit != null && take.equals(limit)) {
        return take;
      }
      return take.add(subsets(length - 1, target, size, limit == null ? null : limit.subtract(take)));
    }

    private Z divide(final boolean equalSize, final Z limit) {
      final int n = mParts.length;
      final long total = mPrefix[n];
      if (n == 0 || (total & 1) != 0 || equalSize && (n & 1) != 0) {
        return Z.ZERO;
      }
      // The largest divisor uniquely selects one of the two sides.
      final long target = total / 2 - mParts[n - 1];
      if (!equalSize && n >= 24 && target > 0 && target <= 1500000) {
        return limit == null ? dense(n - 1, (int) target) : bounded(n - 1, (int) target, limit.intValueExact());
      }
      return subsets(n - 1, target, equalSize ? n / 2 - 1 : -1, limit);
    }

    private boolean odd() {
      final int n = mParts.length;
      final long total = mPrefix[n];
      final long target = total / 2 - mParts[n - 1];
      if ((total & 1) != 0 || target < 0) {
        return false;
      }
      if (target > 1500000) {
        return divide(false, null).isOdd();
      }
      final Z mask = Z.ONE.shiftLeft(target + 1).subtract(1);
      Z parity = Z.ONE;
      // The bisection count is the coefficient modulo 2 of the product
      // of (1+x^d) for all weights except the anchored largest one.
      for (int k = 0; k < n - 1 && mParts[k] <= target; ++k) {
        parity = parity.xor(parity.shiftLeft(mParts[k])).and(mask);
      }
      return parity.testBit((int) target);
    }

    private Z record(final Z best) {
      final int n = mParts.length;
      final long total = mPrefix[n];
      if (n == 0 || (total & 1) != 0) {
        return Z.ZERO;
      }
      final long target = total / 2 - mParts[n - 1];
      if (target < 0) {
        return Z.ZERO;
      }
      int length = n - 1;
      while (length > 0 && mParts[length - 1] > target) {
        --length;
      }
      // Positive weights mean solutions form an antichain of subsets.
      // The middle binomial coefficient bounds its size by Sperner's theorem.
      if (length + 1 < best.bitLength() || Binomial.binomial(length, length / 2).compareTo(best) <= 0) {
        return Z.ZERO;
      }
      return divide(false, null);
    }

    private Z dense(final int length, final int target) {
      final long[] counts = new long[target + 1];
      counts[0] = 1;
      int reach = 0;
      for (int k = 0; k < length && mParts[k] <= target; ++k) {
        final int d = (int) mParts[k];
        reach = Math.min(target, reach + d);
        for (int s = reach; s >= d; --s) {
          counts[s] += counts[s - d];
          if (counts[s] < 0) {
            return denseExact(length, target);
          }
        }
      }
      return Z.valueOf(counts[target]);
    }

    private Z bounded(final int length, final int target, final int cap) {
      final Z mask = Z.ONE.shiftLeft(target + 1L).subtract(1);
      final Z[] counts = new Z[cap];
      final Z[] shifted = new Z[cap];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int k = 0; k < length && mParts[k] <= target; ++k) {
        for (int j = 0; j < cap; ++j) {
          shifted[j] = counts[j].shiftLeft(mParts[k]).and(mask);
        }
        for (int j = cap - 1; j >= 0; --j) {
          // A bit in layer j means at least j+1 ways. Combine the two
          // disjoint families of subsets that use or omit the new item.
          Z next = counts[j].or(shifted[j]);
          for (int l = 0; l < j; ++l) {
            next = next.or(counts[l].and(shifted[j - l - 1]));
          }
          counts[j] = next;
        }
        if (counts[cap - 1].testBit(target)) {
          return Z.valueOf(cap);
        }
      }
      for (int j = cap - 2; j >= 0; --j) {
        if (counts[j].testBit(target)) {
          return Z.valueOf(j + 1);
        }
      }
      return Z.ZERO;
    }

    private Z denseExact(final int length, final int target) {
      final Z[] counts = new Z[target + 1];
      counts[0] = Z.ONE;
      int reach = 0;
      for (int k = 0; k < length && mParts[k] <= target; ++k) {
        final int d = (int) mParts[k];
        reach = Math.min(target, reach + d);
        for (int s = reach; s >= d; --s) {
          final Z count = counts[s - d];
          if (count != null) {
            counts[s] = counts[s] == null ? count : counts[s].add(count);
          }
        }
      }
      return counts[target] == null ? Z.ZERO : counts[target];
    }
  }

  /**
   * Count unordered equal-sum partitions.
   * @param n number to obtain divisors from
   * @param kind divisor set
   * @return the number of partitions
   */
  public static Z count(final long n, final Kind kind) {
    return new Sums(weights(n, kind)).divide(false, null);
  }

  /**
   * Test whether an equal-sum partition exists.
   * @param n number to obtain divisors from
   * @param kind divisor set
   * @param equalSize require equally many divisors on each side
   * @return whether the partition exists
   */
  public static boolean exists(final long n, final Kind kind, final boolean equalSize) {
    return !new Sums(weights(n, kind)).divide(equalSize, Z.ONE).isZero();
  }

  /**
   * Test whether exactly one equal-sum partition exists.
   * @param n number to obtain divisors from
   * @param kind divisor set
   * @return whether the partition is unique
   */
  public static boolean unique(final long n, final Kind kind) {
    return new Sums(weights(n, kind)).divide(false, Z.TWO).isOne();
  }

  /**
   * Test whether precisely two equal-sum partitions exist.
   * @param n number to obtain divisors from
   * @return whether there are exactly two partitions
   */
  public static boolean two(final long n) {
    return new Sums(weights(n, Kind.ORDINARY)).divide(false, Z.THREE).equals(Z.TWO);
  }

  /**
   * Test whether the number of equal-sum partitions is odd.
   * @param n number to obtain divisors from
   * @return whether the partition count is odd
   */
  public static boolean odd(final long n) {
    return new Sums(weights(n, Kind.ORDINARY)).odd();
  }

  /**
   * Test whether the divisors and the proper nondivisors separately admit equal sums.
   * @param n number to test
   * @return whether both partitions exist
   */
  public static boolean symmetrical(final long n) {
    final long[] d = weights(n, Kind.ORDINARY);
    final Sums sums = new Sums(d);
    final long total = Math.multiplyExact(n, n - 1) / 2 - sums.mPrefix[d.length - 1];
    if ((total & 1) != 0 || sums.divide(false, Z.ONE).isZero()) {
      return false;
    }
    final int half = Math.toIntExact(total / 2);
    final Z mask = Z.ONE.shiftLeft(half + 1L).subtract(1);
    Z reachable = Z.ONE;
    for (int k = 1; k < n && k <= half; ++k) {
      if (n % k != 0) {
        reachable = reachable.or(reachable.shiftLeft(k)).and(mask);
        if (reachable.testBit(half)) {
          return true;
        }
      }
    }
    return reachable.testBit(half);
  }

  /**
   * Test whether the Zumkeller divisors themselves admit equal sums.
   * @param n number to test
   * @return whether the partition exists
   */
  public static boolean zumkellerDivisors(final long n) {
    final long[] candidates = Arrays.stream(weights(n, Kind.ORDINARY)).filter(d -> exists(d, Kind.ORDINARY, false)).toArray();
    return !new Sums(candidates).divide(false, Z.ONE).isZero();
  }

  /** Reuse already tested divisors during an increasing search. */
  public static final class ZumkellerDivisorTest {
    private final Map<Long, Boolean> mKnown = new HashMap<>();

    /**
     * Test whether the Zumkeller divisors themselves admit equal sums.
     * @param n number to test
     * @return whether the partition exists
     */
    public boolean test(final long n) {
      final long[] candidates = Arrays.stream(weights(n, Kind.ORDINARY))
        .filter(d -> mKnown.computeIfAbsent(d, k -> exists(k, Kind.ORDINARY, false))).toArray();
      return !new Sums(candidates).divide(false, Z.ONE).isZero();
    }
  }

  /** Positions of strict positive records in the number of bisections. */
  public static class Records extends Sequence1 {
    private final Sequence mCandidates;
    private final Kind mKind;
    private Z mBest = Z.ZERO;

    /**
     * Construct the record sequence.
     * @param candidates increasing sequence containing all possible record locations
     * @param kind divisor set
     */
    protected Records(final Sequence candidates, final Kind kind) {
      mCandidates = candidates;
      mKind = kind;
    }

    @Override
    public Z next() {
      while (true) {
        final Z n = mCandidates.next();
        final long value = n.longValueExact();
        final long[] parts;
        if (mKind == Kind.NONUNITARY) {
          final FactorSequence fs = Jaguar.factor(n);
          final int count = fs.sigma0().intValueExact() - (1 << fs.toZArray().length);
          // There are 2^omega unitary divisors. Anchoring the largest
          // remaining divisor leaves at most 2^(count-1) subsets.
          if (count < mBest.bitLength() || count == 0) {
            continue;
          }
          parts = nonunitary(value, fs);
        } else {
          parts = weights(value, mKind);
        }
        final Z ways = new Sums(parts).record(mBest);
        if (ways.compareTo(mBest) > 0) {
          mBest = ways;
          return n;
        }
      }
    }
  }

  /** Expand divisor-set predicates preserved by coprime squarefree factors. */
  public static class CoreMultiples extends Sequence1 {
    private static final class Progression implements Comparable<Progression> {
      private final Z mCore;
      private int mIndex = 0;
      private Z mValue;

      private Progression(final Z core) {
        mCore = core;
        mValue = core;
      }

      @Override
      public int compareTo(final Progression other) {
        return mValue.compareTo(other.mValue);
      }
    }

    private final Kind mKind;
    private final Sequence mPowerful = new A001694();
    private final MemorySequence mSquarefree = MemorySequence.cachedSequence(new A005117());
    private final PriorityQueue<Progression> mRows = new PriorityQueue<>();
    private Z mCore = mPowerful.next();

    /**
     * Construct the multiplicative expansion.
     * @param kind a divisor set scaled by any coprime squarefree factor
     */
    protected CoreMultiples(final Kind kind) {
      mKind = kind;
    }

    @Override
    public Z next() {
      // The powerful part is unique. Open an unseen row only when its
      // least possible value can precede the current minimum.
      while (mRows.isEmpty() || mCore.compareTo(mRows.peek().mValue) <= 0) {
        if (exists(mCore.longValueExact(), mKind, false)) {
          mRows.add(new Progression(mCore));
        }
        mCore = mPowerful.next();
      }
      final Progression row = mRows.remove();
      final Z value = row.mValue;
      Z cofactor;
      do {
        cofactor = mSquarefree.a(++row.mIndex);
      } while (!cofactor.gcd(row.mCore).isOne());
      row.mValue = cofactor.multiply(row.mCore);
      mRows.add(row);
      return value;
    }
  }

  /**
   * Count equal-sum partitions of the divisors with an extra unit divisor.
   * @param n number to obtain divisors from
   * @param labelled distinguish the two unit divisors
   * @return the number of partitions
   */
  public static Z withExtraOne(final long n, final boolean labelled) {
    if (n == 1) {
      return Z.ONE;
    }
    // The usual divisor sum is odd exactly for squares and twice squares.
    if (!Z.valueOf(n).isSquare() && ((n & 1) != 0 || !Z.valueOf(n / 2).isSquare())) {
      return Z.ZERO;
    }
    final long[] parts = weights(n, Kind.ORDINARY);
    final Sums sums = new Sums(Arrays.copyOfRange(parts, 1, parts.length - 1));
    final int len = sums.mParts.length;
    final long target = (sums.mPrefix[len] - n) / 2 + 1;
    Z count = Z.ZERO;
    for (int k = 0; k <= 2; ++k) {
      final long t = target - k;
      final Z ways = len >= 24 && t > 0 && t <= 1500000 ? sums.dense(len, (int) t) : sums.subsets(len, t, -1, null);
      count = count.add(labelled && k == 1 ? ways.multiply2() : ways);
    }
    return count;
  }
}
