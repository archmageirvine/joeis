package irvine.oeis.a347;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the flags of subspaces in dimensions up to three.
 * @author Gregory Morse
 */
public class A347485Test extends TestCase {

  public void testFlags() {
    for (int q = 2; q <= 11; ++q) {
      final A347485 seq = new A347485(q);
      assertEquals(Z.ONE, seq.next());
      assertEquals(Z.ONE, seq.next());
      assertEquals(Z.valueOf(q + 1), seq.next());
      assertEquals(Z.ONE, seq.next());
      final Z planes = Z.valueOf(q * q + q + 1);
      assertEquals(planes, seq.next());
      assertEquals(planes.multiply(q + 1), seq.next());
    }
  }
}
