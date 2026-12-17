package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A347048Test extends TestCase {

  public void testInterleaving() {
    final Sequence even = new A347048();
    final Sequence odd = new A347049();
    final Sequence equal = new A347464();
    assertEquals(Z.ONE, even.next());
    assertEquals(Z.ZERO, odd.next());
    assertEquals(Z.ONE, equal.next());
    assertEquals(Z.THREE, even.skip(14).next());
    assertEquals(Z.FOUR, odd.skip(14).next());
    assertEquals(Z.FIVE, equal.skip(4).next());
  }
}
