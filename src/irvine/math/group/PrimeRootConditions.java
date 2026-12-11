package irvine.math.group;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;

/**
 * Counts and extrema of specified sets of primitive roots of a prime modulus.
 * @author Gregory Morse
 */
public final class PrimeRootConditions {

  /** Increasing forms below the modulus. */
  public enum Form {
    /** One plus a square, starting with 1. */
    SQUARE_PLUS_ONE,
    /** Positive triangular numbers. */
    TRIANGULAR,
    /** Products of two consecutive positive integers. */
    CONSECUTIVE_PRODUCT,
    /** Partition numbers. */
    PARTITION,
    /** Sums of initial segments of the primes. */
    PRIME_PREFIX
  }

  /** Functions of prime arguments, reduced modulo the prime modulus. */
  public enum PrimeArgument {
    /** One less than a power of 2. */
    MERSENNE,
    /** A factorial. */
    FACTORIAL,
    /** A Catalan number. */
    CATALAN,
    /** A partition number. */
    PARTITION,
    /** A Bell number. */
    BELL,
    /** A power of 2 minus its exponent. */
    POWER_MINUS_EXPONENT
  }

  private static final long FLAG_LIMIT = 1 << 20;
  private static final Bells BELLS = new Bells();
  private final long mP;
  private final PrimitiveRoots mRoots;
  private final Fast mPrime = new Fast();
  private boolean[] mFlags;

  private static final class Bells {
    private final List<Z> mValues = new ArrayList<>(List.of(Z.ONE));
    private Z[] mRow = {Z.ONE};

    private synchronized Z get(final int n) {
      // Retain only the last row of Aitken's triangle and the Bell prefix.
      while (mValues.size() <= n) {
        final Z[] next = new Z[mRow.length + 1];
        next[0] = mRow[mRow.length - 1];
        for (int j = 1; j < next.length; ++j) {
          next[j] = next[j - 1].add(mRow[j - 1]);
        }
        mValues.add(next[0]);
        mRow = next;
      }
      return mValues.get(n);
    }
  }

  /**
   * Prepare the primitive roots.
   * @param prime the prime modulus
   */
  public PrimeRootConditions(final long prime) {
    mP = prime;
    mRoots = new PrimitiveRoots(prime);
  }

  private boolean root(final long n) {
    if (n <= 0 || n >= mP) {
      return false;
    }
    if (mP > FLAG_LIMIT) {
      return mRoots.contains(n);
    }
    if (mFlags == null) {
      mFlags = new boolean[(int) mP];
      mRoots.forEach(g -> mFlags[(int) g] = true);
    }
    return mFlags[(int) n];
  }

  private long modAdd(final long a, final long b) {
    return a >= mP - b ? a - (mP - b) : a + b;
  }

  private long formValue(final Form form, final long k) {
    switch (form) {
      case SQUARE_PLUS_ONE:
        return k != 0 && k > (mP - 2) / k ? mP : k * k + 1;
      case TRIANGULAR:
        final long a = (k & 1) == 0 ? k / 2 : k;
        final long b = (k & 1) == 0 ? k + 1 : k / 2 + 1;
        return a > (mP - 1) / b ? mP : a * b;
      case CONSECUTIVE_PRODUCT:
        return k > (mP - 1) / (k + 1) ? mP : k * (k + 1);
      case PARTITION:
        final Z value = Functions.PARTITIONS.z(k);
        return value.compareTo(Z.valueOf(mP)) >= 0 ? mP : value.longValueExact();
      default:
        throw new IllegalArgumentException();
    }
  }

  /**
   * Evaluate a root restriction to an increasing set of integer values.
   * @param form the set of values
   * @param first whether to return the least root rather than a count
   * @return the count or the least root, with zero returned on an empty set
   */
  public long form(final Form form, final boolean first) {
    long count = 0;
    long prev = 1;
    long g = 0;
    for (long k = form == Form.SQUARE_PLUS_ONE ? 0 : 1; ; ++k) {
      if (form == Form.PRIME_PREFIX) {
        prev = mPrime.nextPrime(prev);
        if (prev >= mP - g) {
          break;
        }
        g += prev;
      } else {
        g = formValue(form, k);
        if (g >= mP) {
          break;
        }
      }
      if (mRoots.contains(g)) {
        if (first) {
          return g;
        }
        ++count;
      }
    }
    return count;
  }

  private long primeValue(final PrimeArgument form, final long k) {
    switch (form) {
      case MERSENNE:
        return LongUtils.modPow(2, k, mP) - 1;
      case PARTITION:
        return Functions.PARTITIONS.z(k).mod(mP);
      case BELL:
        return BELLS.get(Math.toIntExact(k)).mod(mP);
      case POWER_MINUS_EXPONENT:
        return Math.floorMod(LongUtils.modPow(2, k, mP) - k, mP);
      default:
        throw new IllegalArgumentException();
    }
  }

  /**
   * Evaluate a condition on values at prime arguments below the full or half modulus.
   * @param form the function of a prime argument
   * @param half restrict the argument to less than half the modulus
   * @param first whether to return the first matching argument rather than a count
   * @param argumentRoot require the argument itself to be a primitive root
   * @return the count or the first argument, with zero returned on an empty set
   */
  public long arguments(final PrimeArgument form, final boolean half, final boolean first, final boolean argumentRoot) {
    if (form == PrimeArgument.CATALAN && !half) {
      throw new IllegalArgumentException("Catalan arguments must be below half the modulus");
    }
    final long bound = half ? (mP - 1) / 2 : mP - 1;
    long count = 0;
    long value = 1;
    long index = 0;
    for (long k = 2; k <= bound; k = mPrime.nextPrime(k)) {
      final long r;
      if (form == PrimeArgument.FACTORIAL) {
        while (index < k) {
          value = LongUtils.modMultiply(value, ++index, mP);
        }
        r = value;
      } else if (form == PrimeArgument.CATALAN) {
        while (index < k) {
          // Here index+1 is below the modulus, so the divisor is invertible.
          ++index;
          final long odd = 2 * index - 1;
          final long numerator = modAdd(odd, odd);
          value = LongUtils.modMultiply(LongUtils.modMultiply(value, numerator, mP),
            LongUtils.modInverse(index + 1, mP), mP);
        }
        r = value;
      } else {
        r = primeValue(form, k);
      }
      if (mRoots.contains(r) && (!argumentRoot || mRoots.contains(k))) {
        if (first) {
          return k;
        }
        ++count;
      }
    }
    return count;
  }

  /**
   * Restrict g by a shifted power of 2 and optionally a factorial.
   * @param first whether to return the least matching g rather than a count
   * @param requireG require g to be a primitive root
   * @param requireFact require (g-1)! to be a primitive root
   * @return the count or the least g, with zero returned on an empty set
   */
  public long powerConditions(final boolean first, final boolean requireG, final boolean requireFact) {
    long power = 2 % mP;
    long factorial = 1;
    long count = 0;
    for (long g = 1; g < mP; ++g) {
      if ((!requireG || root(g)) && root(Math.floorMod(power - 1, mP)) && (!requireFact || root(factorial))) {
        if (first) {
          return g;
        }
        ++count;
      }
      power = modAdd(power, power);
      if (requireFact) {
        factorial = LongUtils.modMultiply(factorial, g, mP);
      }
    }
    return count;
  }

  /**
   * Count interior triples of consecutive primitive roots.
   * @return the number of triples
   */
  public long triples() {
    long count = 0;
    for (long g = 2; g < mP - 1; ++g) {
      if (root(g - 1) && root(g) && root(g + 1)) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Find the longest run of consecutive primitive roots.
   * @return the run length
   */
  public long longestRun() {
    long max = 0;
    long run = 0;
    for (long g = 1; g < mP; ++g) {
      run = root(g) ? run + 1 : 0;
      max = Math.max(max, run);
    }
    return max;
  }

  /**
   * Count primitive roots whose sum with their inverse is also a primitive root.
   * @return the number of roots satisfying the extra condition
   */
  public long inverseSums() {
    return mRoots.count(g -> root(modAdd(g, LongUtils.modInverse(g, mP))));
  }

  /**
   * Count prime arguments q smaller than n for which qn or q(n-q) is a primitive root.
   * @param n the index bound
   * @param complement use n-q instead of n
   * @return the number of qualifying primes
   */
  public long rankProducts(final long n, final boolean complement) {
    long count = 0;
    for (long q = 2; q < n; q = mPrime.nextPrime(q)) {
      if (mRoots.contains(LongUtils.modMultiply(q, complement ? n - q : n, mP))) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Count primes below the modulus which generate both specified groups.
   * @param second the greater prime modulus
   * @return the number of common prime roots
   */
  public long commonPrimes(final long second) {
    final PrimitiveRoots other = new PrimitiveRoots(second);
    long count = 0;
    for (long q = 2; q < mP; q = mPrime.nextPrime(q)) {
      if (mRoots.contains(q) && other.contains(q)) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Find the least positive composite representative of any primitive root.
   * @return the least composite generator
   */
  public long leastComposite() {
    long n = 3;
    while (true) {
      ++n;
      if (!mPrime.isPrime(n) && mRoots.contains(n % mP)) {
        return n;
      }
    }
  }

  /**
   * Find the least positive squarefree representative of any primitive root.
   * @return the least squarefree generator
   */
  public long leastSquarefree() {
    long n = 0;
    while (true) {
      ++n;
      if (mRoots.contains(n % mP) && Predicates.SQUARE_FREE.is(n)) {
        return n;
      }
    }
  }
}
