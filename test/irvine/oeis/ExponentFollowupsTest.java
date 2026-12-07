package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a225.A225547;
import irvine.oeis.a276.A276076;
import irvine.oeis.a289.A289234;
import irvine.oeis.a328.A328617;
import irvine.oeis.a392.A392865;
import irvine.oeis.a392.A392870;
import irvine.oeis.a392.A392871;
import junit.framework.TestCase;

/**
 * Independent checks of exponent-coordinate and modular computations.
 * @author Gregory Morse
 */
public class ExponentFollowupsTest extends TestCase {

  private static boolean fixed(final int n) {
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      final int row = Functions.PRIME_PI.i(p) - 1;
      int e = fs.getExponent(p);
      if (row >= Integer.SIZE) {
        return false;
      }
      for (int k = 0; e != 0; ++k, e >>>= 1) {
        if ((e & 1) != 0 && (fs.getExponent(Functions.PRIME.z(k + 1)) >>> row & 1) == 0) {
          return false;
        }
      }
    }
    return true;
  }

  public void testFixedPointEnumeration() {
    final Sequence seq = new A225547();
    for (int n = 1; n <= 20000; ++n) {
      if (fixed(n)) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(20000)) > 0);
  }

  public void testDigitInverses() {
    final DirectSequence digit = new A289234();
    final DirectSequence power = new A328617();
    for (int n = 0; n < 180; ++n) {
      final Z v = digit.a(n);
      assertEquals(Z.valueOf(n), digit.a(v));
      assertEquals(Functions.PRIMORIAL_BASE_EXP.z(v), power.a(Functions.PRIMORIAL_BASE_EXP.z(n)));
    }
  }

  public void testFactorialDigits() {
    final DirectSequence seq = new A276076();
    for (int n = 0; n < 200; ++n) {
      Z expected = Z.ONE;
      for (int k = 1; k < 8; ++k) {
        final Z d = Z.valueOf(n).divide(Functions.FACTORIAL.z(k)).mod(Z.valueOf(k + 1));
        expected = expected.multiply(Functions.PRIME.z(k).pow(d));
      }
      assertEquals(expected, seq.a(n));
    }
  }

  public void testModularInverse() {
    final DirectSequence residues = new A392865();
    final DirectSequence inverse = new A392870();
    for (int n = 1; n < 150; ++n) {
      final Z p = Functions.NEXT_PRIME.z(Jaguar.factor(n).largestPrimeFactor());
      assertEquals(Z.ONE, residues.a(n).multiply(inverse.a(n)).mod(p));
    }
  }

  public void testResidueOnePositions() {
    final Sequence seq = new A392871();
    final DirectSequence residues = new A392865();
    for (int n = 1; n < 70000; ++n) {
      if (residues.a(n).isOne()) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(70000)) >= 0);
  }
}
