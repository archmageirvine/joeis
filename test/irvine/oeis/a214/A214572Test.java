package irvine.oeis.a214;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A214572Test extends TestCase {

  public void testTrees() {
    final A214572 seq = new A214572();
    final int count = new A000081().a(8).intValueExact();
    long last = 0;
    for (int k = 0; k < count; ++k) {
      final Z value = seq.next();
      final long n = value.longValueExact();
      assertTrue(n > last);
      assertEquals(8, new MatulaTree(n).size());
      last = n;
    }
    assertNull(seq.next());
  }
}
