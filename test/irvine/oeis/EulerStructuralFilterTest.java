package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a228.A228058;
import irvine.oeis.a354.A354344;
import irvine.oeis.a354.A354362;
import irvine.oeis.a387.A387166;
import junit.framework.TestCase;

/**
 * Compare the structural restrictions with direct evaluation.
 * @author Gregory Morse
 */
public class EulerStructuralFilterTest extends TestCase {

  public void testEulerIntersection() {
    final Sequence source = new A228058();
    final Sequence golomb = new A354362();
    final Sequence commonGcd = new A387166();
    final A003961 shift = new A003961();
    final Z cap = Z.valueOf(140000);
    for (Z n = source.next(); n.compareTo(cap) <= 0; n = source.next()) {
      final Z sum = Functions.SIGMA1.z(n);
      final Z shifted = shift.a(n);
      final Z g = n.gcd(shifted);
      if (!g.isOne() && g.equals(sum.gcd(shifted))) {
        assertEquals(n, commonGcd.next());
      }
      if (!A354344.matches(n) && Functions.PHI.z(n).equals(Functions.PHI.z(sum))) {
        assertEquals(n, golomb.next());
      }
    }
    assertTrue(commonGcd.next().compareTo(cap) > 0);
    assertTrue(golomb.next().compareTo(cap) > 0);
  }
}
