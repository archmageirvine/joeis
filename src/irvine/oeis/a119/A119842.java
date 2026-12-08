package irvine.oeis.a119;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A119842 Number of alternating linear extensions of the divisor lattice of n.
 * @author Gregory Morse
 */
public class A119842 extends Sequence1 {

  private static final class Census {
    private final Map<BigInteger, Z> mMemo = new HashMap<>();
    private final BigInteger[] mColor = {BigInteger.ZERO, BigInteger.ZERO};
    private final BigInteger[] mPredecessors;

    private Census(final List<Integer> exponents, final int size) {
      mPredecessors = new BigInteger[size];
      for (int i = 0; i < size; ++i) {
        BigInteger need = BigInteger.ZERO;
        int stride = 1;
        int rank = 0;
        for (final int e : exponents) {
          final int width = e + 1;
          final int digit = i / stride % width;
          if (digit != 0) {
            need = need.setBit(i - stride);
          }
          rank += digit;
          stride *= width;
        }
        mPredecessors[i] = need;
        mColor[rank & 1] = mColor[rank & 1].setBit(i);
      }
    }

    private Z count(final BigInteger used, final int rank) {
      if (rank == mPredecessors.length) {
        return Z.ONE;
      }
      final Z old = mMemo.get(used);
      if (old != null) {
        return old;
      }
      Z total = Z.ZERO;
      BigInteger remaining = mColor[rank & 1].andNot(used);
      while (remaining.signum() != 0) {
        final int i = remaining.getLowestSetBit();
        if (mPredecessors[i].andNot(used).signum() == 0) {
          total = total.add(count(used.setBit(i), rank + 1));
        }
        remaining = remaining.clearBit(i);
      }
      mMemo.put(used, total);
      return total;
    }

    private static Z count(final long used, final int rank, final long[] need, final long[] colors, final Map<Long, Z> memo) {
      if (rank == need.length) {
        return Z.ONE;
      }
      final Z old = memo.get(used);
      if (old != null) {
        return old;
      }
      Z total = Z.ZERO;
      long remaining = colors[rank & 1] & ~used;
      while (remaining != 0) {
        final int i = Long.numberOfTrailingZeros(remaining);
        final long bit = 1L << i;
        if ((need[i] & ~used) == 0) {
          total = total.add(count(used | bit, rank + 1, need, colors, memo));
        }
        remaining ^= bit;
      }
      memo.put(used, total);
      return total;
    }

    private Z count() {
      if (mPredecessors.length > Long.SIZE) {
        return count(BigInteger.ZERO, 0);
      }
      final long[] need = new long[mPredecessors.length];
      for (int k = 0; k < need.length; ++k) {
        need[k] = mPredecessors[k].longValue();
      }
      return count(0, 0, need, new long[] {mColor[0].longValue(), mColor[1].longValue()}, new HashMap<>());
    }
  }

  private final Map<List<Integer>, Z> mCounts = new HashMap<>();
  private long mN = 0;

  private static Z count(final List<Integer> exponents) {
    int totalRank = 0;
    int size = 1;
    for (final int e : exponents) {
      size = Math.multiplyExact(size, e + 1);
      totalRank += e;
    }
    if (exponents.size() <= 1) {
      return Z.ONE;
    }
    // The top divisor's parity must agree with the parity of its position.
    if (((size - 1 - totalRank) & 1) != 0) {
      return Z.ZERO;
    }
    return new Census(exponents, size).count();
  }

  @Override
  public Z next() {
    long n = ++mN;
    final List<Integer> exponents = new ArrayList<>();
    // Sequential small arguments need only trial division; avoid eagerly
    // building a prime sieve much larger than the numbers being factored.
    for (long p = 2; p <= n / p; ++p) {
      if (n % p == 0) {
        int exponent = 0;
        do {
          n /= p;
          ++exponent;
        } while (n % p == 0);
        exponents.add(exponent);
      }
    }
    if (n > 1) {
      exponents.add(1);
    }
    Collections.sort(exponents);
    return mCounts.computeIfAbsent(exponents, A119842::count);
  }
}
