package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.a292.A292627;
import irvine.oeis.a294.A294212;
import irvine.oeis.a294.A294616;
import junit.framework.TestCase;

/**
 * Tests for columns obtained by EGF translation and exponentiation.
 * @author Gregory Morse
 */
public class EgfRelativeArrayTest extends TestCase {

  public void testBinomialTranslationOfBesselSeries() {
    final A292627 seq = new A292627();
    assertEquals(Z.SIX, seq.matrixElement(4, 0));
    assertEquals(Z.valueOf(19), seq.matrixElement(4, 1));
  }

  public void testRestrictedProductBound() {
    final A294212 seq = new A294212();
    assertEquals(Z.ZERO, seq.matrixElement(2, 0));
    assertEquals(Z.THREE, seq.matrixElement(2, 1));
    assertEquals(Z.FIVE, seq.matrixElement(2, 2));
  }

  public void testFractionalProductExponent() {
    final A294616 seq = new A294616();
    assertEquals(Z.NEG_ONE, seq.matrixElement(1, 0));
    assertEquals(Z.NEG_ONE, seq.matrixElement(2, 0));
    assertEquals(Z.TWO.negate(), seq.matrixElement(2, 1));
  }
}
