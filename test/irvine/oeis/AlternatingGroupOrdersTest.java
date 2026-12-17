package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a145.A145752;
import junit.framework.TestCase;

/**
 * Compare cycle types with direct group enumeration.
 * @author Gregory Morse
 */
public class AlternatingGroupOrdersTest extends TestCase {

  public void testCounts() {
    final A145752 seq = new A145752();
    for (final Z value : AlternatingGroupOrders.count(7)) {
      assertEquals(seq.next(), value);
    }
    for (int n = 8; n <= 12; ++n) {
      Z total = Z.ZERO;
      for (final Z value : AlternatingGroupOrders.count(n)) {
        total = total.add(value);
      }
      assertEquals(Functions.FACTORIAL.z(n).divide2(), total);
    }
  }
}
