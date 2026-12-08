package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows.Row;
import junit.framework.TestCase;

/**
 * Direct enumeration of progression partitions by summing their parts.
 * @author Gregory Morse
 */
public class ProgressionPartitionRowsTest extends TestCase {
  public void testFirstPart() {
    for (int d = 1; d <= 6; ++d) {
      for (int n = 1; n <= 42; ++n) {
        for (int length = 1; length <= n; ++length) {
          int first = 0;
          for (int a = 1; a <= n; ++a) {
            int total = 0;
            for (int j = 0; j < length; ++j) {
              total += a + j * d;
            }
            if (total == n) {
              first = a;
            }
          }
          assertEquals(first, ProgressionPartitionRows.first(n, length, d));
        }
      }
    }
  }

  public void testFirstPartSum() {
    for (int n = 1; n <= 42; ++n) {
      long result = 0;
      for (int p = 1; p <= n; ++p) {
        int total = 0;
        int term = p;
        while (total < n) {
          total += term++;
        }
        if (total == n) {
          result += p;
        }
      }
      assertEquals(result, ProgressionPartitionRows.sum(n, (p, k) -> p));
    }
  }

  public void testOddDivisorRowOrder() {
    final Sequence seq = new ProgressionPartitionRows(1, Row.ODD_DIVISORS);
    // At n=9 the admissible lengths 1, 2, 3 give divisors 1, 9, 3.
    // Reverse that order, not the numerical values of the divisors.
    final long[] values = {1, 1, 3, 1, 1, 5, 1, 3, 1, 7, 1, 1, 3, 9, 1};
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }
}
