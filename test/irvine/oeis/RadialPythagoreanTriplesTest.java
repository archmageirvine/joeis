package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the radial parametrization.
 * @author Gregory Morse
 */
public class RadialPythagoreanTriplesTest extends TestCase {

  public void testTriples() {
    final Sequence seq = new RadialPythagoreanTriples(3, Z::valueOf);
    for (int r = 3; r <= 100; ++r) {
      final Z a = seq.next();
      final Z b = seq.next();
      final Z c = seq.next();
      assertEquals(c.square(), a.square().add(b.square()));
      assertEquals(Z.ONE, a.gcd(b));
      assertEquals(a.multiply(r), b.add(c));
    }
  }
}
