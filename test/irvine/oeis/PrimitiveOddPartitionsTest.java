package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a000.A000009;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimitiveOddPartitionsTest extends TestCase {

  public void testCoprime() {
    final Sequence seq = new PrimitiveOddPartitions(new A000009(), true, Z.ONE);
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 24; ++n) {
      assertEquals(IntegerPartition.count(n, p -> {
        long gcd = 0;
        for (final int v : p) {
          if ((v & 1) == 0) {
            return false;
          }
          gcd = Functions.GCD.l(gcd, v);
        }
        return gcd == 1;
      }), seq.next());
    }
  }
}
