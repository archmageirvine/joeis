package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000012;
import irvine.oeis.a000.A000110;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class MultipleBlockTransformTest extends TestCase {

  public void testAllBlocks() {
    final Sequence seq = new MultipleBlockTransform(1, new A000012());
    final Sequence bell = new A000110();
    for (int n = 0; n < 20; ++n) {
      assertEquals(bell.next(), seq.next());
    }
  }

  public void testEvenBlocks() {
    final Sequence seq = new MultipleBlockTransform(2, new A000012());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.FOUR, seq.next());
    assertEquals(Z.valueOf(31), seq.next());
  }
}
