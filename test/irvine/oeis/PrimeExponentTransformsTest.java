package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.PrimorialFactors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a097.A097246;
import irvine.oeis.a108.A108951;
import irvine.oeis.a225.A225546;
import irvine.oeis.a246.A246277;
import irvine.oeis.a329.A329038;
import irvine.oeis.a331.A331309;
import junit.framework.TestCase;

/**
 * Compare the factor-vector implementations with literal small computations.
 * @author Gregory Morse
 */
public class PrimeExponentTransformsTest extends TestCase {

  public void testInflationAndCarry() {
    final DirectSequence inflation = new A108951();
    final DirectSequence carry = new A097246();
    for (long n = 1; n <= 24; ++n) {
      final Z input = Z.valueOf(n);
      Z v = inflation.a(n);
      assertEquals(input, PrimorialFactors.deflate(v));
      Z next;
      while (!(next = carry.a(v)).equals(v)) {
        v = next;
      }
      assertEquals(v, PrimorialFactors.carryInflation(input));
    }
  }

  public void testTekDivisorCount() {
    final DirectSequence literal = new A225546();
    final DirectSequence fast = new A331309();
    for (long n = 1; n <= 18; ++n) {
      assertEquals(Functions.SIGMA0.z(literal.a(n)), fast.a(n));
    }
  }

  public void testPrimorialColumn() {
    final DirectSequence literal = new A246277();
    final DirectSequence fast = new A329038();
    for (long n = 0; n < 180; ++n) {
      final Z word = Functions.PRIMORIAL_BASE_EXP.z(n);
      assertEquals(word, PrimorialFactors.fromDigits(Z.valueOf(n)).product());
      assertEquals(literal.a(word), fast.a(n));
    }
  }

  public void testDivisorDigitMaximum() {
    for (long n = 1; n <= 150; ++n) {
      Z all = Z.ONE;
      Z proper = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final Z value = Functions.PRIMORIAL_BASE_EXP.z(d);
        all = all.lcm(value);
        if (!d.equals(Z.valueOf(n))) {
          proper = proper.lcm(value);
        }
      }
      assertEquals(Functions.PRIMORIAL_BASE_LOG.z(all), PrimorialFactors.divisorDigitMaximum(Z.valueOf(n), false));
      assertEquals(Functions.PRIMORIAL_BASE_LOG.z(proper), PrimorialFactors.divisorDigitMaximum(Z.valueOf(n), true));
    }
  }
}
