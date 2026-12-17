package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a050.A050278;

/**
 * Multiples of permutations of the ten decimal digits which are themselves permutations.
 * @author Gregory Morse
 */
public final class PandigitalMultiples {

  private static final long[] COUNTS = new long[9];
  private static final long[] FIRST = new long[9];
  private static final long[] LAST = new long[9];
  private static final List<Z> FOUR_OR_MORE = new ArrayList<>();

  static {
    final A050278 numbers = new A050278();
    for (Z m; (m = numbers.next()) != null; ) {
      final long v = m.longValueExact();
      int others = 0;
      for (int k = 1; k * v < 10000000000L; ++k) {
        if (k == 1 || Functions.SYNDROME.i(k * v) == 1023) {
          if (++COUNTS[k - 1] == 1) {
            FIRST[k - 1] = v;
          }
          LAST[k - 1] = v;
          if (k > 1) {
            ++others;
          }
        }
      }
      if (others >= 4) {
        FOUR_OR_MORE.add(m);
      }
    }
  }

  private PandigitalMultiples() { }

  /** @return counts by multiplier */
  public static long[] counts() {
    return COUNTS.clone();
  }

  /** @return least multiplicands by multiplier */
  public static long[] first() {
    return FIRST.clone();
  }

  /** @return greatest multiplicands by multiplier */
  public static long[] last() {
    return LAST.clone();
  }

  /** @return numbers with at least four other pandigital multiples */
  public static Z[] fourOrMore() {
    return FOUR_OR_MORE.toArray(new Z[0]);
  }
}
