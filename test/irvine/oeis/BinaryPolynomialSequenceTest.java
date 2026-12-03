package irvine.oeis;

import java.util.Map;

import irvine.factor.prime.PrimeCountSieve;
import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check binary factoring by multiplication, factor counting, and a known repeated factor.
 * @author Gregory Morse
 */
public class BinaryPolynomialSequenceTest extends TestCase {

  public void testFactorizations() {
    for (int n = 1; n <= 256; ++n) {
      final Z code = Z.valueOf(n);
      Z product = Z.ONE;
      boolean squarefree = true;
      for (final Map.Entry<Z, Integer> p : BinaryPolynomial.factor(code).entrySet()) {
        assertTrue(BinaryPolynomial.isIrreducible(p.getKey()));
        for (int j = 0; j < p.getValue(); ++j) {
          product = BinaryPolynomial.multiply(product, p.getKey());
        }
        squarefree &= p.getValue() == 1;
      }
      assertEquals(code, product);
      assertEquals(squarefree, BinaryPolynomial.isSquareFree(code));
    }
    assertEquals(Map.of(Z.TWO, 2, Z.THREE, 1), BinaryPolynomial.factor(Z.valueOf(12)));
    assertEquals(Map.of(Z.valueOf(7), 2), BinaryPolynomial.factor(Z.valueOf(21)));
    assertFalse(BinaryPolynomialTransforms.sameFactors(Z.valueOf(25)));
    assertEquals(Z.valueOf(25), BinaryPolynomialTransforms.ordinaryProduct(Z.valueOf(25)));
  }

  public void testAntidiagonalAndTrace() {
    assertEquals(Z.THREE, BinaryPolynomial.gcd(Z.valueOf(9), Z.valueOf(5)));
    final NonzeroBinaryTraceSequence counts = new NonzeroBinaryTraceSequence(8);
    assertEquals(Z.ONE, counts.next());
    assertEquals(Z.FOUR, counts.next());
    assertEquals(Z.valueOf(21), counts.next());
  }

  public void testPrimeCounts() {
    for (int n = 0; n < 1000; ++n) {
      assertEquals(Functions.PRIME_PI.l(n), PrimeCountSieve.count(n));
    }
    assertEquals(50847534L, PrimeCountSieve.count(1000000000L));
  }
}
