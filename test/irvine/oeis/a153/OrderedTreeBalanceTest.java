package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057164;
import junit.framework.TestCase;

/**
 * Tests sign reversal under reflection and the first difference between the variants.
 * @author Gregory Morse
 */
public class OrderedTreeBalanceTest extends TestCase {

  public void testReflection() {
    final Sequence trees = new A014486();
    for (int n = 0; n < 1000; ++n) {
      final Z tree = trees.next();
      final Z mirror = A057164.bcr(tree);
      assertEquals(A153240.balance(tree, true).negate(), A153240.balance(mirror, true));
      assertEquals(A153240.balance(tree, false).negate(), A153240.balance(mirror, false));
    }
  }

  public void testCenterRule() {
    final Sequence a = new A153240();
    final Sequence b = new A153241();
    for (int n = 0; n < 268; ++n) {
      assertEquals(a.next(), b.next());
    }
    assertEquals(Z.TWO, a.next());
    assertEquals(Z.ONE, b.next());
  }
}
