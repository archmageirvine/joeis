package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class LinearProductDiagonalTest extends TestCase {

  public void testBinomial() {
    final Sequence seq = new LinearProductDiagonal(k -> Z.ONE, n -> 0, n -> 1);
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.THREE, seq.next());
    assertEquals(Z.TEN, seq.next());
  }
}
