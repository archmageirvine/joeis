package irvine.oeis;

import java.util.function.IntToLongFunction;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Independent checks from the square-sum definitions of the theta functions.
 * @author Gregory Morse
 */
public class JacobiThetaProductSequenceTest extends TestCase {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private static final int LIMIT = 30;

  private Polynomial<Z> theta(final int d, final boolean four) {
    Polynomial<Z> p = RING.one();
    for (int j = 1; d * j * j <= LIMIT; ++j) {
      final int weight = four && (j & 1) == 1 ? -2 : 2;
      p = RING.add(p, RING.monomial(Z.valueOf(weight), d * j * j));
    }
    return p;
  }

  private Polynomial<Z> direct(final IntToLongFunction three, final IntToLongFunction four) {
    Polynomial<Z> numerator = RING.one();
    Polynomial<Z> denominator = RING.one();
    for (int k = 1; k <= LIMIT; ++k) {
      final int p3 = Math.toIntExact(three.applyAsLong(k));
      final int p4 = Math.toIntExact(four.applyAsLong(k));
      if (p3 >= 0) {
        numerator = RING.multiply(numerator, RING.pow(theta(k, false), p3, LIMIT), LIMIT);
      } else {
        denominator = RING.multiply(denominator, RING.pow(theta(k, false), -p3, LIMIT), LIMIT);
      }
      if (p4 >= 0) {
        numerator = RING.multiply(numerator, RING.pow(theta(k, true), p4, LIMIT), LIMIT);
      } else {
        denominator = RING.multiply(denominator, RING.pow(theta(k, true), -p4, LIMIT), LIMIT);
      }
    }
    return RING.series(numerator, denominator, LIMIT);
  }

  public void testEulerExponents() {
    final IntToLongFunction three = k -> (k & 1) == 1 ? k : -1;
    final IntToLongFunction four = k -> -(k % 3);
    final Sequence product = new JacobiThetaProductSequence(three, four, 1);
    final Polynomial<Z> expected = direct(three, four);
    for (int n = 0; n <= LIMIT; ++n) {
      assertEquals(expected.coeff(n), product.next());
    }
  }

  public void testRootAndDivisorProduct() {
    final Sequence root = new JacobiThetaProductSequence(k -> 1, k -> -1, 2);
    Polynomial<Z> series = RING.zero();
    for (int n = 0; n <= LIMIT; ++n) {
      series = RING.add(series, RING.monomial(root.next(), n));
    }
    assertEquals(direct(k -> 1, k -> -1), RING.multiply(series, series, LIMIT));
    for (int k = 1; k <= 12; ++k) {
      final int index = k;
      final Polynomial<Z> expected = direct(d -> index % d == 0 ? 1 : 0, d -> 0);
      for (int n = 0; n <= LIMIT; ++n) {
        assertEquals(expected.coeff(n), JacobiThetaProductSequence.divisorProduct(n, k));
      }
    }
  }
}
