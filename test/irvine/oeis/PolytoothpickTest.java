package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a160.A160172;
import irvine.oeis.a161.A161206;
import irvine.oeis.a161.A161420;
import irvine.oeis.a170.A170883;
import irvine.oeis.a172.A172304;
import irvine.oeis.a172.A172308;
import irvine.oeis.a172.A172310;
import junit.framework.TestCase;

/**
 * Tests for oriented polytoothpick growth.
 * @author Gregory Morse
 */
public class PolytoothpickTest extends TestCase {

  private static void prefix(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testNeighbourRules() {
    prefix(new A161206(), 0, 1, 3, 7, 13, 21, 31, 43, 57, 69);
    prefix(new A161420(), 0, 1, 3, 5, 7, 11, 19, 25, 31, 39);
    prefix(new A160172(), 0, 1, 4, 9, 18, 27, 36, 49);
    prefix(new A170883(), 0, 1, 3, 7, 12, 17, 24, 35, 46, 53);
  }

  public void testOldEdgesAndBoundary() {
    prefix(new A172310().skip(11), 117, 141, 165, 203, 237, 279, 313);
    prefix(new A172304().skip(11), 134, 166, 190, 238, 278, 302, 318);
    prefix(new A172308().skip(9), 27, 33, 41, 47, 59, 69, 75, 79);
  }
}
