package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a378.A378575;
import irvine.oeis.a384.A384777;
import junit.framework.TestCase;

/**
 * Tests for incremental ordinary-series iteration and the square array of powers.
 * @author Gregory Morse
 */
public class OrdinaryColumnRecoveryTest extends TestCase {

  public void testIteratedRoot() {
    final Sequence root = new SeriesIterationRoot(5);
    final Sequence original = new A378575();
    for (int n = 1; n <= 12; ++n) {
      assertEquals(original.next(), root.next());
    }
  }

  public void testPowerArray() {
    final A384777 seq = new A384777();
    assertEquals(Z.ZERO, seq.matrixElement(1, 0));
    assertEquals(Z.valueOf(19), seq.matrixElement(3, 1));
    assertEquals(Z.SEVEN, seq.matrixElement(2, 2));
  }
}
