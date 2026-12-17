package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Test rebasing of successive Catalan blocks.
 * @author Gregory Morse
 */
public class CatalanPermutationStatisticTest extends TestCase {

  public void testOrder() {
    final Sequence seq = new CatalanPermutationStatistic(new FiniteSequence(0, 1, 3, 2, 5, 6, 4, 8, 7), Permutation::order);
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.valueOf(6), seq.next());
  }
}
