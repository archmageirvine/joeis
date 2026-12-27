package irvine.oeis.a260;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A260387 Numbers n = d_0d_1...d_n (n &lt; 10) such that d_i is the number of digits equal to i in n (base b), where b is less than 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A260387 extends FiniteSequence {

  private static void search(final TreeSet<Long> values, final int[] digits, final int base, final int k, final int left, final long n) {
    if (left == 0) {
      for (long t = n; t < 10000000000L; t *= 10) {
        final int[] counts = new int[10];
        for (long m = t; m > 0; m /= base) {
          ++counts[(int) (m % base)];
        }
        if (Arrays.equals(digits, counts)) {
          values.add(t);
        }
      }
    } else if (k < base) {
      for (int d = k == 0 ? 1 : 0; d <= 9 && d <= left; ++d) {
        digits[k] = d;
        search(values, digits, base, k + 1, left - d, 10 * n + d);
      }
      digits[k] = 0;
    }
  }

  /** Construct the sequence. */
  public A260387() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> values = new TreeSet<>();
    for (int base = 2; base <= 9; ++base) {
      // The sum of the inventory digits is the length in that base.
      int length = 1;
      for (long place = 1; place < 10000000000L; place *= base) {
        search(values, new int[10], base, 0, length++, 0);
      }
    }
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }
}
