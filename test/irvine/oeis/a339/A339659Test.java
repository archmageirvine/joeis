package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000569;
import junit.framework.TestCase;

/**
 * Tests for the graphical partition triangle and complementary counts.
 * @author Gregory Morse
 */
public class A339659Test extends TestCase {

  public void testRowSums() {
    final Sequence triangle = new A339659();
    final Sequence graphical = new A000569().prepend(1);
    final Sequence nongraphical = new A339617();
    for (int n = 0; n <= 12; ++n) {
      Z total = Z.ZERO;
      for (int k = 0; k <= 2 * n; ++k) {
        total = total.add(triangle.next());
      }
      assertEquals(graphical.next(), total);
      assertEquals(Functions.PARTITIONS.z(2L * n), total.add(nongraphical.next()));
    }
  }
}
