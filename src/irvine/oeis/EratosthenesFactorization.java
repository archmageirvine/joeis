package irvine.oeis;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a055.A055396;
import irvine.oeis.a246.A246277;
import irvine.oeis.a246.A246278;

/**
 * Coordinates and factorization induced by the Eratosthenes sieve array.
 * @author Gregory Morse
 */
public final class EratosthenesFactorization {

  private static final int DENSE_BITS = 17;

  private static final class Dense {
    private static final Dense COORDINATES = new Dense();
    private final int[] mRows = new int[1 << DENSE_BITS];
    private final int[] mColumns = new int[mRows.length];
    private final int[] mPrimes;

    Dense() {
      final int[] primes = new int[mRows.length];
      final int[] counts = new int[mRows.length];
      int rank = 0;
      mColumns[1] = 1;
      for (int n = 2; n < mRows.length; ++n) {
        if (mRows[n] == 0) {
          primes[++rank] = n;
          for (int k = n; k < mRows.length; k += n) {
            if (mRows[k] == 0) {
              mRows[k] = rank;
            }
          }
        }
        mColumns[n] = ++counts[mRows[n]];
      }
      mPrimes = Arrays.copyOf(primes, rank + 1);
    }
  }

  private final A055396 mRows = new A055396();
  private final A246277 mShiftedOrdinal = new A246277();
  private final EratosthenesSieveArray mSieve = new EratosthenesSieveArray();
  private final A246278 mShifted = new A246278();
  private final PrimeShiftFactors mShifter = new PrimeShiftFactors(false);

  /**
   * Return the common row of a number in the two arrays.
   * @param n number to locate
   * @return one-based index of its least prime factor, or 0 for 1
   */
  public int row(final Z n) {
    return n.bitLength() <= DENSE_BITS ? Dense.COORDINATES.mRows[n.intValue()] : mRows.a(n).intValueExact();
  }

  private Z prime(final int rank) {
    return rank < Dense.COORDINATES.mPrimes.length ? Z.valueOf(Dense.COORDINATES.mPrimes[rank]) : Functions.PRIME.z(rank);
  }

  /**
   * Return the column of a number in either array.
   * @param n number to locate
   * @param shifted whether to use the prime-shift array
   * @return one-based column, for n greater than 1
   */
  public Z column(final Z n, final boolean shifted) {
    if (shifted) {
      return mShiftedOrdinal.a(n);
    }
    if (n.isEven()) {
      return n.divide2();
    }
    if (n.bitLength() <= DENSE_BITS) {
      return Z.valueOf(Dense.COORDINATES.mColumns[n.intValue()]);
    }
    // For sparse large queries, rank the cofactor among the integers
    // surviving deletion of the primes smaller than its row prime.
    final Z p = Functions.LPF.z(n);
    return roughCount(n.divide(p), Functions.PRIME_PI.z(p).intValueExact() - 1);
  }

  /**
   * Rank a number in a known Eratosthenes row without generating earlier rows.
   * @param row index of the least prime divisor
   * @param n number to locate in that row
   * @return the column
   */
  public Z sieveColumn(final int row, final Z n) {
    return roughCount(n.divide(prime(row)), row - 1);
  }

  private Z roughCount(final Z limit, final int excluded) {
    if (excluded == 0 || limit.isZero()) {
      return limit;
    }
    final Z p = prime(excluded);
    if (limit.compareTo(p) <= 0) {
      return Z.ONE;
    }
    if (limit.bitLength() < Long.SIZE && p.square().compareTo(limit) > 0) {
      return Functions.PRIME_PI.z(limit).subtract(excluded - 1L);
    }
    return roughCount(limit, excluded - 1).subtract(roughCount(limit.divide(p), excluded - 1));
  }

  /**
   * Return the entry in either array.
   * @param row row, starting at 1
   * @param column column, starting at 1
   * @param shifted whether to use the prime-shift array
   * @return the entry
   */
  public Z entry(final int row, final Z column, final boolean shifted) {
    if (row == 1) {
      return column.multiply2();
    }
    if (!shifted) {
      if (row == 2) {
        return column.multiply2().subtract(1).multiply(3);
      }
      if (column.bitLength() <= DENSE_BITS) {
        return mSieve.a(row, column.intValueExact());
      }
      Z lo = column.subtract(1);
      Z hi = column;
      while (roughCount(hi, row - 1).compareTo(column) < 0) {
        lo = hi;
        hi = hi.multiply2();
      }
      while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
        final Z mid = lo.add(hi).divide2();
        if (roughCount(mid, row - 1).compareTo(column) < 0) {
          lo = mid;
        } else {
          hi = mid;
        }
      }
      return hi.multiply(prime(row));
    }
    return column.bitLength() < Integer.SIZE ? mShifted.a(row, column.intValueExact())
      : mShifter.shift(Jaguar.factor(column.multiply2()), row - 1).product();
  }

  /**
   * Transfer a number at unchanged coordinates to the other array.
   * @param n number to transfer
   * @param shifted whether to use the prime-shift array as the destination
   * @return the entry with the same row and column in the destination
   */
  public Z exchange(final Z n, final boolean shifted) {
    return n.isOne() ? Z.ONE : entry(row(n), column(n, !shifted), shifted);
  }

  /**
   * Move an entry by a fixed number of rows of the Eratosthenes array.
   * @param n number to move
   * @param rows signed displacement
   * @return entry in the same column of the requested row
   */
  public Z shift(final Z n, final int rows) {
    return n.isOne() || rows == 0 ? n : entry(Math.addExact(row(n), rows), column(n, false), false);
  }

  /**
   * Return the ordinary factorization of the recursive prime-shift image.
   * @param n number to factor
   * @return factorization with the prime labels and exponents of the image
   */
  public FactorSequence factors(Z n) {
    final FactorSequence result = new FactorSequence();
    int rows = 0;
    while (!n.isOne()) {
      final int r = Math.addExact(rows, row(n));
      final Z c = column(n, false);
      final int v = c.getLowestSetBit();
      // This step forms twice the image of c, then shifts every prime
      // index. With the accumulated shift, the leading prime is p_r.
      // The image commutes with doubling, so consume all powers of 2 in c.
      result.add(prime(r), FactorSequence.PRIME, v + 1);
      n = c.shiftRight(v);
      rows = r - 1;
    }
    return result;
  }

  /**
   * Invert the recursive prime-shift permutation.
   * @param n ordinary factorization image
   * @return corresponding Eratosthenes label
   */
  public Z inverse(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence factors = Jaguar.factor(n);
    final Z[] primes = factors.toZArray();
    int r = Functions.PRIME_PI.z(primes[primes.length - 1]).intValueExact();
    Z value = Z.ONE;
    for (int k = primes.length - 1; k >= 0; --k) {
      final int previous = k == 0 ? 1 : Functions.PRIME_PI.z(primes[k - 1]).intValueExact();
      // Undo the preceding shifts. Multiplication by a power of two
      // commutes with the inverse, so it only changes the column.
      value = entry(r - previous + 1, value.shiftLeft(factors.getExponent(primes[k]) - 1), false);
      r = previous;
    }
    return value;
  }

  /**
   * Discard the least factor in the sieve factorization.
   * @param n number to factor
   * @param all whether to discard all copies of the factor
   * @return the remaining factorization encoded in the Eratosthenes array
   */
  public Z discard(final Z n, final boolean all) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final Z c = column(n, false);
    return shift(all ? c.shiftRight(c.getLowestSetBit()) : c, row(n) - 1);
  }
}
