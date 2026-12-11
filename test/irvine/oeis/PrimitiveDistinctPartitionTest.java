package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for primitive distinct partitions.
 * @author Gregory Morse
 */
public class PrimitiveDistinctPartitionTest extends TestCase {

  private long brute(final int total, final int parts, final int min, final int gcd) {
    if (parts == 0) {
      return total == 0 && gcd == 1 ? 1 : 0;
    }
    long count = 0;
    for (int p = min; p * parts <= total; ++p) {
      count += brute(total - p, parts - 1, p + 1, Functions.GCD.i(gcd, p));
    }
    return count;
  }

  public void testBruteForce() {
    for (int parts = 3; parts <= 10; ++parts) {
      final Sequence seq = new PrimitiveDistinctPartition(parts);
      for (int n = seq.getOffset(); n <= seq.getOffset() + 24; ++n) {
        assertEquals(Z.valueOf(brute(n, parts, 1, 0)), seq.next());
      }
    }
  }
}
