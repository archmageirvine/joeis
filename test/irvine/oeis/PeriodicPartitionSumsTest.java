package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PeriodicPartitionSumsTest extends TestCase {

  public void testRows() {
    for (final boolean reverse : new boolean[] {false, true}) {
      for (final boolean skew : new boolean[] {false, true}) {
        final Sequence seq = new PeriodicPartitionSums(skew, reverse);
        assertEquals(Z.ONE, seq.next());
        for (int n = 1; n <= 16; ++n) {
          final int[] row = new int[n + 1];
          final IntegerPartition ip = new IntegerPartition(n);
          int[] p;
          while ((p = ip.next()) != null) {
            int sum = 0;
            for (int i = 0; i < p.length; ++i) {
              final int v = p[reverse ? p.length - 1 - i : i];
              sum += (skew ? "+--+" : "++--").charAt(i % 4) == '+' ? v : -v;
            }
            ++row[(n + sum) / 2];
          }
          for (final int count : row) {
            assertEquals(Z.valueOf(count), seq.next());
          }
        }
      }
    }
  }
}
