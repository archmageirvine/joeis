package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a228.A228058;
import irvine.oeis.a386.A386427;
import irvine.oeis.a388.A388276;
import junit.framework.TestCase;

/**
 * Compare the product generators with small direct Euler candidate scans.
 * @author Gregory Morse
 */
public class EulerSquareFormTest extends TestCase {

  private Z largestPower(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z p = fs.largestPrimeFactor();
    return p.pow(fs.getExponent(p));
  }

  public void testCandidateSets() {
    final Sequence source = new A228058();
    final Sequence nondeficient = new A386427();
    final Sequence samePower = new A388276();
    final Z cap = Z.valueOf(100000);
    for (Z n = source.next(); n.compareTo(cap) <= 0; n = source.next()) {
      final Z sum = Functions.SIGMA1.z(n);
      if (sum.compareTo(n.multiply2()) >= 0) {
        assertEquals(n, nondeficient.next());
      }
      if (largestPower(n).equals(largestPower(sum))) {
        assertEquals(n, samePower.next());
      }
    }
    assertTrue(nondeficient.next().compareTo(cap) > 0);
    assertTrue(samePower.next().compareTo(cap) > 0);
  }
}
