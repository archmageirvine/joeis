package irvine.oeis.gf;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test both means against the limiting functional equation.
 * @author Gregory Morse
 */
public class ReciprocalMeanSequenceTest extends TestCase {

  public void testEquation() {
    final PolynomialRingField<Z> ring = new PolynomialRingField<>(IntegerField.SINGLETON);
    for (int k = 0; k <= 9; ++k) {
      final int power = k == 0 ? 3 : k;
      final Sequence seq = new ReciprocalMeanSequence(power, k == 0);
      final Z[] c = new Z[13];
      for (int i = 0; i < c.length; ++i) {
        c[i] = seq.next();
      }
      assertEquals(Z.TWO, c[1]);
      final Polynomial<Z> f = Polynomial.create(c);
      final Polynomial<Z> x = ring.negate(ring.pow(f, power, 11)).shift(1);
      assertEquals(ring.one(), ring.multiply(f, ring.substitute(f, x, 12), 12));
    }
  }
}
