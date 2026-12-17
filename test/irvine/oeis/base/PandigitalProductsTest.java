package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PandigitalProductsTest extends TestCase {

  public void testThree() {
    final PandigitalProducts seq = new PandigitalProducts(3, 2);
    for (final int n : new int[] {102, 120, 201, 210}) {
      assertEquals(Z.valueOf(n), seq.next());
    }
    assertNull(seq.next());
  }
}
