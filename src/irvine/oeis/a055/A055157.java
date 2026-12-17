package irvine.oeis.a055;

import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A055157 n has distinct digits and n=a-b where a has the digits of n in descending order and b has the digits of n in ascending order (perhaps with leading zeros).
 * @author Georg Fischer, Gregory Morse
 */
public class A055157 extends FiniteSequence {

  protected A055157(final int order) {
    super(0, FINITE, new Z[0]);
    final TreeMap<Long, Long> solutions = new TreeMap<>();
    for (int mask = 1; mask < 1024; ++mask) {
      long high = 0;
      long low = 0;
      for (int d = 0; d < 10; ++d) {
        if ((mask & (1 << d)) != 0) {
          low = 10 * low + d;
        }
        if ((mask & (1 << (9 - d))) != 0) {
          high = 10 * high + 9 - d;
        }
      }
      final long diff = high - low;
      if (diff > 0 && Functions.DIGIT_LENGTH.i(diff) == Integer.bitCount(mask) && Functions.DISTINCT_DIGIT_COUNT.i(diff) == Integer.bitCount(mask)) {
        int digits = 0;
        for (long k = diff; k != 0; k /= 10) {
          digits |= 1 << (k % 10);
        }
        if (digits == mask) {
          solutions.put(diff, order == 0 ? diff : order == 1 ? high : low);
        }
      }
    }
    for (final long n : solutions.values()) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A055157() {
    this(0);
  }
}
