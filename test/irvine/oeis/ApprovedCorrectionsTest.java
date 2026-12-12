package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a128.A128047;
import irvine.oeis.a217.A217405;
import irvine.oeis.a218.A218355;
import junit.framework.TestCase;

/**
 * Checks the boundary conventions of the recently corrected sequences.
 * @author Gregory Morse
 */
public class ApprovedCorrectionsTest extends TestCase {

  public void testPascalProduct() {
    final Sequence seq = new A128047();
    for (int n = 0; n < 20; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(seq.next());
      }
      assertEquals(Z.ONE, sum);
    }
  }

  public void testOddGaps() {
    final Sequence seq = new A218355();
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ONE, seq.next());
  }

  public void testDivisorFamilies() {
    assertTrue(DivisorSetPartitions.layers(120, 3));
    assertFalse(DivisorSetPartitions.layers(60, 3));
    assertEquals(Z.valueOf(36), new A217405().next());
  }
}
