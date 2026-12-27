package irvine.oeis.a172;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A172415 Numbers equal to the product of (each of its decimal digits, plus the number of decimal digits).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A172415 extends FiniteSequence {

  private static void search(final TreeSet<Z> values, final int[] counts, final int k, final int left, final int min, final long product) {
    if (left == 0) {
      final int[] digits = new int[10];
      for (long t = product; t > 0; t /= 10) {
        ++digits[(int) (t % 10)];
      }
      if (Arrays.equals(counts, digits)) {
        values.add(Z.valueOf(product));
      }
    } else {
      for (int d = min; d < 10; ++d) {
        ++counts[d];
        search(values, counts, k, left - 1, d, product * (d + k));
        --counts[d];
      }
    }
  }

  /** Construct the sequence. */
  public A172415() {
    super(1, FINITE, new Z[0]);
    // With k >= 10 digits the product is at least k^k >= 10^k.
    final TreeSet<Z> values = new TreeSet<>();
    for (int k = 1; k < 10; ++k) {
      search(values, new int[10], k, k, 0, 1);
    }
    for (final Z n : values) {
      add(n);
    }
  }
}
