package irvine.oeis.a169;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.GaloisField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a058.A058945;

/**
 * A169905 Carryless products of exactly two carryless primes.
 * @author Gregory Morse
 */
public class A169905 extends FilterSequence {

  private static final GaloisField FIELD = new GaloisField(5);
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(FIELD);

  private static Polynomial<Z> quinary(final String s) {
    final List<Z> coefficients = new ArrayList<>(s.length());
    for (int k = s.length() - 1; k >= 0; --k) {
      coefficients.add(Z.valueOf((s.charAt(k) - '0') % 5));
    }
    return new Polynomial<>(Z.ZERO, Z.ONE, coefficients);
  }

  private static boolean isSemiprime(final Z n) {
    final String digits = n.toString();
    Z binary = Z.ZERO;
    for (int k = 0; k < digits.length(); ++k) {
      binary = binary.multiply2().add((digits.charAt(k) - '0') & 1);
    }
    final Polynomial<Z> poly = quinary(digits);
    // Each irreducible changes exactly one CRT component.
    // Products of these elements cannot have a zero component.
    if (poly.degree() < 0 || binary.isZero()) {
      return false;
    }
    final int count = BinaryPolynomial.factor(binary).values().stream().mapToInt(Integer::intValue).sum();
    if (count == 2) {
      return poly.degree() == 0;
    }
    if (count == 1) {
      return poly.degree() > 0 && IrreduciblePolynomials.isIrreducible(FIELD, poly);
    }
    if (count != 0 || poly.degree() < 2) {
      return false;
    }
    final A058945 monic = new A058945();
    while (true) {
      final Polynomial<Z> p = quinary(monic.next().toString());
      if (2 * p.degree() > poly.degree()) {
        return false;
      }
      // The enumerated divisor is monic, so its leading coefficient is one.
      Polynomial<Z> remainder = poly;
      Polynomial<Z> quotient = RING.zero();
      while (remainder.degree() >= p.degree()) {
        final Polynomial<Z> term = RING.monomial(remainder.leadingCoeff(), remainder.degree() - p.degree());
        quotient = RING.add(quotient, term);
        remainder = RING.subtract(remainder, RING.multiply(p, term));
      }
      if (RING.isZero(remainder)) {
        return IrreduciblePolynomials.isIrreducible(FIELD, quotient);
      }
    }
  }

  /** Construct the sequence. */
  public A169905() {
    super(1, new A000027(), A169905::isSemiprime);
  }
}
