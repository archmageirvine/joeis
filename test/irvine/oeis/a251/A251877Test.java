package irvine.oeis.a251;

import junit.framework.TestCase;

/**
 * Check initial squares.
 * @author Gregory Morse
 */
public class A251877Test extends TestCase {

  public void testSquares() {
    final A251877 seq = new A251877();
    assertEquals(5495, seq.next().intValueExact());
    assertEquals(16857, seq.next().intValueExact());
  }
}
