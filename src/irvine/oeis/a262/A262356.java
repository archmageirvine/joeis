package irvine.oeis.a262;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A262356 a(1) = 1; for n &gt; 1, let s denote the digit-string of a(n-1) with the first digit omitted. Then a(n) is the smallest number not yet present which starts with s, omitting leading zeros.
 * @author Gregory Morse
 */
public class A262356 extends Sequence1 {

  private final Map<Long, BitSet> mUsed = new HashMap<>();
  private final Map<Long, Long> mLast = new HashMap<>();
  private long mPrefix = 0;

  // Sparse blocks: the permutation can jump far ahead of its index.
  private boolean take(final long n) {
    final BitSet block = mUsed.computeIfAbsent(n >>> 12, k -> new BitSet());
    final int bit = (int) (n & 4095);
    if (block.get(bit)) {
      return false;
    }
    block.set(bit);
    return true;
  }

  @Override
  public Z next() {
    long n = mLast.getOrDefault(mPrefix, Math.max(1, mPrefix));
    long scale = 1;
    if (mPrefix != 0) {
      while (n / scale > mPrefix) {
        scale = Math.multiplyExact(scale, 10);
      }
    }
    while (!take(n)) {
      ++n;
      if (mPrefix != 0 && n / scale != mPrefix) {
        scale = Math.multiplyExact(scale, 10);
        n = Math.multiplyExact(mPrefix, scale);
      }
    }
    // Only cache prefixes for which rescanning the short suffixes is costly.
    if (mPrefix == 0 || scale >= 100) {
      mLast.put(mPrefix, n);
    }
    long lead = 1;
    while (n / lead >= 10) {
      lead *= 10;
    }
    mPrefix = n % lead;
    return Z.valueOf(n);
  }
}
