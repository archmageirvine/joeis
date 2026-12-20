package irvine.oeis.a236;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A236372 Terms of A050973 that give minimum record values for A050973(k)/A050972(k).
 * @author Georg Fischer
 */
public class A236372 extends Sequence1 {

  private static final int BLOCK = 100000;
  private static final long MASK = (1L << 30) - 1;
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK);
  private final TreeMap<Long, Long> mPairs = new TreeMap<>();
  private long[] mBuffer = new long[BLOCK];
  private long mStart = 2;
  private long mGap = 1;
  private long mSmall = 0;

  private void search() {
    // The record is 1 + gap/small. For n >= start only m > start/record
    // can improve it. Re-sieve this overlap to include cross-boundary pairs.
    final long overlap = Z.valueOf(mStart).multiply(mGap).divide(mSmall + mGap).longValueExact();
    final long lo = Math.max(1, mStart - overlap);
    final long end = Math.addExact(mStart, Math.max(BLOCK, overlap / 3));
    if (end - lo > MASK) {
      throw new UnsupportedOperationException("Friendly pair window too large");
    }
    int size = 0;
    for (long base = lo; base < end; base += BLOCK) {
      mSigma.sieve(base, 1);
      for (int k = 0; k < BLOCK && base + k < end; ++k) {
        final long n = base + k;
        final long s = mSigma.value(k);
        final long g = Functions.GCD.l(n, s);
        // Equal reduced denominators imply a gap of at least n/g.
        if (g > mSmall / mGap) {
          if (size == mBuffer.length) {
            mBuffer = Arrays.copyOf(mBuffer, size + size / 2);
          }
          // Pack a fingerprint of the reduced fraction and an ordered offset.
          final long hash = (s / g) * 0x9E3779B97F4A7C15L + (n / g) * 0xC2B2AE3D27D4EB4FL;
          mBuffer[size++] = (hash & ~MASK) | (n - lo);
        }
      }
    }
    Arrays.sort(mBuffer, 0, size);
    for (int i = 1; i < size; ++i) {
      final long n = lo + (mBuffer[i] & MASK);
      if (n >= mStart) {
        for (int j = i - 1; j >= 0 && (mBuffer[j] & ~MASK) == (mBuffer[i] & ~MASK); --j) {
          final long m = lo + (mBuffer[j] & MASK);
          // Check collisions exactly. Only the closest smaller friend matters.
          if (Functions.SIGMA1.z(m).multiply(n).equals(Functions.SIGMA1.z(n).multiply(m))) {
            mPairs.put(n, m);
            break;
          }
        }
      }
    }
    mStart = end;
  }

  @Override
  public Z next() {
    while (true) {
      if (mPairs.isEmpty()) {
        search();
      } else {
        final Map.Entry<Long, Long> pair = mPairs.pollFirstEntry();
        final long n = pair.getKey();
        final long m = pair.getValue();
        if (Z.valueOf(n - m).multiply(mSmall).compareTo(Z.valueOf(mGap).multiply(m)) < 0) {
          mGap = n - m;
          mSmall = m;
          return Z.valueOf(n);
        }
      }
    }
  }
}
