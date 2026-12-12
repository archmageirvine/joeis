package irvine.oeis.a326;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the constructive enumeration with a direct scan.
 * @author Gregory Morse
 */
public class A326151Test extends TestCase {

  public void testEnumeration() {
    final A326151 seq = new A326151();
    for (long n = 1; n <= 2000; ++n) {
      final FactorSequence fs = Jaguar.factor(n);
      Z p = Z.ONE;
      Z s = Z.ZERO;
      for (final Z q : fs.toZArray()) {
        final Z index = Functions.PRIME_PI.z(q);
        final int exponent = fs.getExponent(q);
        s = s.add(index.multiply(exponent));
        p = p.multiply(index.pow(exponent));
      }
      if (p.equals(s.multiply2())) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(2000)) > 0);
  }
}
