package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a393.A393888;
import irvine.oeis.a396.A396992;
import junit.framework.TestCase;

/**
 * Tests for ordinary powers and compositional iterates.
 * @author Gregory Morse
 */
public class OrdinaryColumnArrayTest extends TestCase {

  public void testWeightedComposition() {
    final Sequence seq = new A393888();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.valueOf(12), seq.next());
    assertEquals(Z.valueOf(116), seq.next());
  }

  public void testSeriesIterate() {
    final A396992 seq = new A396992();
    assertEquals(Z.ONE, seq.matrixElement(1, 0));
    assertEquals(Z.ZERO, seq.matrixElement(2, 0));
    assertEquals(Z.ONE, seq.matrixElement(2, 1));
    assertEquals(Z.TWO, seq.matrixElement(2, 2));
  }
}
