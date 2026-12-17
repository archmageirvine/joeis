package irvine.oeis.a235;

import irvine.math.q.Q;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A235123Test extends TestCase {

  public void testRounding() {
    assertEquals(Z.ONE, new A235123(2, (x, y) -> new Q(1, 4)).next());
    assertEquals(Z.ZERO, new A235123(2, (x, y) -> new Q(249999, 1000000)).next());
    assertEquals(Z.ONE, new A235123(2, (x, y) -> new Q(250001, 1000000)).next());
  }
}
