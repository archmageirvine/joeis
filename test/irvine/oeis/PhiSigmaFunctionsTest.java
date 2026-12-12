package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftDivisors;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a062.A062401;
import irvine.oeis.a062.A062402;
import junit.framework.TestCase;

/**
 * Compare the direct calculations with the existing compositions and factorized shifts.
 * @author Gregory Morse
 */
public class PhiSigmaFunctionsTest extends TestCase {

  public void testCompositions() {
    final Sequence left = new A062401();
    final Sequence right = new A062402();
    for (long n = 1; n <= 200; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(left.next(), PhiSigmaFunctions.phiSigma(value));
      assertEquals(right.next(), PhiSigmaFunctions.sigmaPhi(value));
    }
  }

  public void testPrimeShiftParts() {
    final A003961 shifted = new A003961();
    for (long n = 1; n <= 500; ++n) {
      final Z k = Z.valueOf(n);
      final Z s = Functions.SIGMA1.z(k);
      final FactorSequence fs = Jaguar.factor(s);
      final Z u = shifted.a(k);
      Z shared = Z.ONE;
      Z sufficient = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final int exponent = fs.getExponent(p);
        final int shiftedExponent = Functions.VALUATION.i(u, p);
        if (shiftedExponent > 0) {
          shared = shared.multiply(p.pow(exponent));
          if (exponent >= shiftedExponent) {
            sufficient = sufficient.multiply(p.pow(exponent));
          }
        }
      }
      assertEquals(shared, PrimeShiftDivisors.product(k, PrimeShiftDivisors.Part.SHARED));
      assertEquals(sufficient, PrimeShiftDivisors.product(k, PrimeShiftDivisors.Part.SUFFICIENT));
      assertEquals(s.divide(shared), PrimeShiftDivisors.product(k, PrimeShiftDivisors.Part.COPRIME));
      assertEquals(s.divide(sufficient), PrimeShiftDivisors.product(k, PrimeShiftDivisors.Part.REMAINDER));
      assertEquals(shared.divide(sufficient), PrimeShiftDivisors.product(k, PrimeShiftDivisors.Part.INSUFFICIENT));
    }
  }
}
