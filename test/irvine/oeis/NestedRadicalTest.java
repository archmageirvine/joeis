package irvine.oeis;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;
import junit.framework.TestCase;

/**
 * Tests for certified nested radicals.
 * @author Gregory Morse
 */
public class NestedRadicalTest extends TestCase {

  public void testGoldenRatio() {
    final CR phi = CR.FIVE.sqrt().add(CR.ONE).divide(CR.TWO);
    final CR nested = new NestedRadical(k -> CR.ONE);
    assertTrue(phi.getApprox(-300).subtract(nested.getApprox(-300)).abs().compareTo(Z.ONE) <= 0);
    final Sequence decimal = new CertifiedDecimalExpansionSequence(nested);
    for (final char c : "1618033988749894848204586834365638117720".toCharArray()) {
      assertEquals(Z.valueOf(c - '0'), decimal.next());
    }
  }

  public void testWeighted() {
    // R(k) = sqrt(1 + (k+1) R(k+1)) has R(k) = k+2.
    final CR radical = new NestedRadical(k -> CR.ONE, k -> Z.valueOf(k + 1), k -> 2, k -> Z.valueOf(k + 2));
    assertEquals(Z.THREE.shiftLeft(300), radical.getApprox(-300));
  }

  public void testChangingDegree() {
    final CR radical = new NestedRadical(k -> CR.valueOf(Z.valueOf(k + 2).pow(k + 1).subtract(k + 3)),
      k -> Z.ONE, k -> k + 1, k -> Z.valueOf(k + 2));
    assertEquals(Z.THREE.shiftLeft(200), radical.getApprox(-200));
  }

  public void testContinuedFraction() {
    final Sequence cf = new CertifiedContinuedFractionSequence(0, new NestedRadical(k -> CR.ONE));
    for (int k = 0; k < 100; ++k) {
      assertEquals(Z.ONE, cf.next());
    }
  }
}
