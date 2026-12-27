package irvine.oeis.a175;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.ZUtils;
import irvine.oeis.FiniteSequence;

/**
 * A175691 a(n) is the smallest positive integer such that a(n)*n is an anagram of a(n)*2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A175691 extends FiniteSequence {

  private static long least(final int n, final int k) {
    // The products must have equal length and agree modulo 9.
    final long step = 9 / Functions.GCD.l(9, Math.abs(n - k));
    for (long p = 1; ; p = Math.multiplyExact(p, 10)) {
      final long lo = (p - 1) / Math.min(n, k) + 1;
      final long hi = (Math.multiplyExact(p, 10) - 1) / Math.max(n, k);
      for (long x = (lo + step - 1) / step * step; x <= hi; x += step) {
        if (Arrays.equals(ZUtils.digitCounts(n * x), ZUtils.digitCounts(k * x))) {
          return x;
        }
      }
    }
  }

  private static long[] terms(final int k) {
    // At n >= 10k the first product always has more digits.
    final long[] res = new long[10 * k - 1];
    for (int n = 1; n <= res.length; ++n) {
      res[n - 1] = least(n, k);
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param k multiplier for the second product
   */
  protected A175691(final int k) {
    super(1, FINITE, terms(k));
  }

  /** Construct the sequence. */
  public A175691() {
    this(2);
  }
}
