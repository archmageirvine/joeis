package irvine.oeis;

import irvine.oeis.a292.A292131;
import irvine.oeis.a292.A292132;
import irvine.oeis.a292.A292133;
import irvine.oeis.a292.A292134;
import junit.framework.TestCase;

/**
 * Check the partition sums against the defining Euler products.
 * @author Gregory Morse
 */
public class DiagonalEntryTest extends TestCase {

  public void testPartitionSums() {
    final A292131 distinct = new A292131();
    final A292133 ordinary = new A292133();
    final Sequence a = new A292132();
    final Sequence b = new A292134();
    for (int n = 0; n <= 24; ++n) {
      assertEquals(distinct.matrixElement(n, n), a.next());
      assertEquals(ordinary.matrixElement(n, n), b.next());
    }
  }
}
