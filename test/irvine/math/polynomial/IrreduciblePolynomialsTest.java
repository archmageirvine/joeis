package irvine.math.polynomial;

import java.util.Iterator;

import irvine.math.group.GaloisField;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 *
 * @author Sean A. Irvine
 */
public class IrreduciblePolynomialsTest extends TestCase {

  public void testCount() {
    assertEquals(Z.ZERO, IrreduciblePolynomials.count(0));
    assertEquals(Z.TWO, IrreduciblePolynomials.count(1));
    assertEquals(Z.ONE, IrreduciblePolynomials.count(2));
    assertEquals(Z.TWO, IrreduciblePolynomials.count(3));
    assertEquals(Z.NINE, IrreduciblePolynomials.count(6));
    assertEquals(Z.valueOf(364722), IrreduciblePolynomials.count(23));
    assertEquals(Z.TWO, IrreduciblePolynomials.cumulativeCount(2));
    assertEquals(Z.valueOf(225), IrreduciblePolynomials.cumulativeCount(10));
  }

  public void testIterator() {
    final Iterator<Polynomial<Z>> pi = IrreduciblePolynomials.iterator();
    assertEquals("x", pi.next().toString());
    assertEquals("1+x", pi.next().toString());
    assertEquals("1+x+x^2", pi.next().toString());
    assertEquals("1+x+x^3", pi.next().toString());
    assertEquals("1+x^2+x^3", pi.next().toString());
    assertEquals("1+x+x^4", pi.next().toString());
    assertEquals("1+x^3+x^4", pi.next().toString());
    assertEquals("1+x+x^2+x^3+x^4", pi.next().toString());
    assertEquals("1+x^2+x^5", pi.next().toString());
    assertEquals("1+x^3+x^5", pi.next().toString());
    assertEquals("1+x+x^2+x^3+x^5", pi.next().toString());
    assertEquals("1+x+x^2+x^4+x^5", pi.next().toString());
    assertEquals("1+x+x^3+x^4+x^5", pi.next().toString());
    assertEquals("1+x^2+x^3+x^4+x^5", pi.next().toString());
    assertEquals("1+x+x^6", pi.next().toString());
  }

  public void testTrinomial() {
    for (final int p : new int[]{2, 3, 5, 7, 11}) {
      final GaloisField field = new GaloisField(p);
      for (int n = 2; n <= 10; ++n) {
        final int[] c = new int[n + 1];
        c[0] = 1;
        c[n] = 1;
        for (int k = 1; k < n; ++k) {
          c[k] = 1;
          assertEquals(IrreduciblePolynomials.isIrreducible(field, Polynomial.create(c)), IrreduciblePolynomials.isIrreducibleTrinomial(field, n, k));
          c[k] = 0;
        }
      }
    }
  }

  public void testExponent() {
    assertEquals(1, IrreduciblePolynomials.exponent(Polynomial.create(1, 1)));
    assertEquals(3, IrreduciblePolynomials.exponent(Polynomial.create(1, 1, 1)));
    assertEquals(31, IrreduciblePolynomials.exponent(Polynomial.create(1, 0, 1, 1, 1, 1)));
  }
}
