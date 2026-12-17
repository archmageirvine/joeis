package irvine.oeis.a271;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class A271617Test extends TestCase {

  public void testTriangle() {
    final A271617 seq = new A271617();
    assertEquals(Z.ZERO, seq.matrixElement(2, 0));
    assertEquals(Z.THREE, seq.matrixElement(2, 1));
    assertEquals(Z.FOUR, seq.matrixElement(2, 3));
    assertEquals(Z.valueOf(27), seq.matrixElement(3, 6));
  }
}
