package irvine.oeis.a244;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test first and last row differences by enumerating the shapes directly.
 * @author Gregory Morse
 */
public class A244295Test extends TestCase {

  public void testDifference() {
    for (int d = 1; d <= 10; ++d) {
      final A244295 seq = new A244295(d);
      for (int n = d + 2; n <= 20; ++n) {
        final IntegerPartition part = new IntegerPartition(n);
        Z count = Z.ZERO;
        int[] p;
        while ((p = part.next()) != null) {
          if (p[0] - p[p.length - 1] == d) {
            count = count.add(IntegerPartition.numStandardYoungTableaux(p));
          }
        }
        assertEquals(count, seq.next());
      }
    }
  }
}
