package irvine.oeis.a353;

import irvine.oeis.a156.A156552;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A353277Test extends TestCase {

  public void testUnaryCode() {
    final A156552 seq = new A156552();
    for (int k = 1; k <= 256; ++k) {
      assertEquals(seq.next(), A353277.code(k));
    }
  }
}
