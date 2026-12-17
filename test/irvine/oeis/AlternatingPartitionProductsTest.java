package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.q.Q;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class AlternatingPartitionProductsTest extends TestCase {

  public void testPairs() {
    final Sequence seq = new AlternatingPartitionProducts(false, false, (q, odd) -> q.isInteger());
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 20; ++n) {
      final IntegerPartition ip = new IntegerPartition(n);
      int[] p;
      int count = 0;
      while ((p = ip.next()) != null) {
        Q q = Q.ONE;
        for (int k = 0; k < p.length; ++k) {
          q = (k & 1) == 0 ? q.multiply(p[k]) : q.divide(p[k]);
        }
        if (q.isInteger()) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
