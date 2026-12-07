package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a108.A108546;
import irvine.oeis.a108.A108549;
import irvine.oeis.a332.A332805;
import junit.framework.TestCase;

/**
 * Tests for the alternating-prime permutation and its inverse.
 * @author Gregory Morse
 */
public class CompositionFamiliesTest extends TestCase {

  public void testPrimeReordering() {
    final Sequence seq = new A108546();
    for (final long expected : new long[] {2, 3, 5, 7, 13, 11, 17, 19, 29, 23}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testInversePrimePositions() {
    final Sequence seq = new A332805();
    for (final long expected : new long[] {1, 2, 3, 4, 6, 5, 7, 8, 10, 9}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testFixedComposite() {
    final Sequence seq = new A108549();
    Z term;
    do {
      term = seq.next();
    } while (term.compareTo(Z.valueOf(143)) < 0);
    assertEquals(Z.valueOf(143), term);
  }
}
