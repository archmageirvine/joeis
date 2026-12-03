package irvine.math.polynomial;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.math.group.GaloisField;
import irvine.math.group.PolynomialRingField;
import irvine.math.z.Z;

/**
 * Operations on binary encoded polynomials over the field of two elements.
 * @author Gregory Morse
 */
public final class BinaryPolynomial {

  private static final GaloisField FIELD = new GaloisField(2);
  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(FIELD);

  private BinaryPolynomial() {
  }

  private static Polynomial<Z> polynomial(final Z code) {
    final List<Z> coefficients = new ArrayList<>(code.bitLength());
    for (int k = 0; k < code.bitLength(); ++k) {
      coefficients.add(code.testBit(k) ? Z.ONE : Z.ZERO);
    }
    return RING.create(coefficients);
  }

  private static Z encode(final Polynomial<Z> polynomial) {
    Z code = Z.ZERO;
    for (int k = 0; k <= polynomial.degree(); ++k) {
      if (!polynomial.coeff(k).isZero()) {
        code = code.setBit(k);
      }
    }
    return code;
  }

  /**
   * Multiply two binary encoded polynomials.
   * @param a first polynomial
   * @param b second polynomial
   * @return encoded product
   */
  public static Z multiply(final Z a, final Z b) {
    return encode(RING.multiply(polynomial(a), polynomial(b)));
  }

  /**
   * Substitute x+1 for x in an encoded polynomial over GF(2).
   * @param code encoded polynomial
   * @return encoded result
   */
  public static Z substituteXPlusOne(final Z code) {
    Z result = Z.ZERO;
    for (int k = code.bitLength() - 1; k >= 0; --k) {
      result = result.xor(result.multiply2());
      if (code.testBit(k)) {
        result = result.xor(Z.ONE);
      }
    }
    return result;
  }

  /**
   * Divide binary encoded polynomials.
   * @param a dividend
   * @param b nonzero divisor
   * @return encoded quotient and remainder
   */
  public static Z[] divideAndRemainder(final Z a, final Z b) {
    final Polynomial<Z>[] qr = RING.divideAndRemainder(polynomial(a), polynomial(b));
    return new Z[] {encode(qr[0]), encode(qr[1])};
  }

  /**
   * Find the monic greatest common divisor.
   * @param a first polynomial
   * @param b second polynomial
   * @return encoded greatest common divisor
   */
  public static Z gcd(final Z a, final Z b) {
    return encode(RING.gcd(polynomial(a), polynomial(b)));
  }

  /**
   * Test irreducibility of a binary encoded polynomial.
   * @param code polynomial
   * @return true for an irreducible polynomial
   */
  public static boolean isIrreducible(final Z code) {
    final int degree = code.bitLength() - 1;
    return degree == 1 || (degree > 1 && code.isOdd() && (code.bitCount() & 1) != 0
      && IrreduciblePolynomials.isIrreducible(FIELD, polynomial(code)));
  }

  /**
   * Test primitivity of a binary encoded polynomial.
   * @param code polynomial
   * @return true for a primitive polynomial
   */
  public static boolean isPrimitive(final Z code) {
    if (Z.TWO.equals(code) || !isIrreducible(code)) {
      return false;
    }
    final Z order = Z.ONE.shiftLeft(code.bitLength() - 1L).subtract(1);
    final Polynomial<Z> f = polynomial(code);
    for (final Z p : Jaguar.factor(order).toZArray()) {
      if (RING.one().equals(IrreduciblePolynomials.powMod(RING, RING.x(), order.divide(p), f))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether a nonzero binary encoded polynomial is squarefree.
   * @param code polynomial
   * @return true for a squarefree polynomial
   */
  public static boolean isSquareFree(final Z code) {
    if (code.isZero()) {
      return false;
    }
    final Polynomial<Z> f = polynomial(code);
    return RING.one().equals(RING.gcd(f, derivative(f)));
  }

  private static Polynomial<Z> derivative(final Polynomial<Z> f) {
    // The usual derivative can retain leading zeros in characteristic two.
    return polynomial(encode(RING.diff(f)));
  }

  // A nonconstant element of the kernel of squaring minus identity gives a proper factor.
  // Eliminate columns of that map and track their preimages as bit vectors.
  private static Polynomial<Z> squareFreeFactor(final Polynomial<Z> f) {
    final int degree = f.degree();
    final Z[] image = new Z[degree];
    final Z[] preimage = new Z[degree];
    final Polynomial<Z> xSquared = RING.multiply(RING.x(), RING.x());
    Polynomial<Z> power = RING.one();
    for (int k = 0; k < degree; ++k) {
      Z v = encode(power).xor(Z.ONE.shiftLeft(k));
      Z p = Z.ONE.shiftLeft(k);
      boolean dependent = true;
      while (!v.isZero()) {
        final int pivot = v.bitLength() - 1;
        if (image[pivot] == null) {
          image[pivot] = v;
          preimage[pivot] = p;
          dependent = false;
          break;
        }
        v = v.xor(image[pivot]);
        p = p.xor(preimage[pivot]);
      }
      if (dependent && !Z.ONE.equals(p)) {
        return RING.gcd(f, polynomial(p));
      }
      power = RING.mod(RING.multiply(power, xSquared), f);
    }
    return f;
  }

  private static void factor(final Polynomial<Z> f, final int multiplicity, final Map<Z, Integer> result) {
    if (f.degree() <= 0) {
      return;
    }
    if (f.degree() == 1) {
      result.merge(encode(f), multiplicity, Integer::sum);
      return;
    }
    final Polynomial<Z> derivative = derivative(f);
    if (RING.zero().equals(derivative)) {
      final List<Z> root = new ArrayList<>();
      for (int k = 0; k <= f.degree(); k += 2) {
        root.add(f.coeff(k));
      }
      factor(RING.create(root), 2 * multiplicity, result);
    } else {
      final Polynomial<Z> repeated = RING.gcd(f, derivative);
      final Polynomial<Z> divisor = repeated.degree() > 0 ? repeated : squareFreeFactor(f);
      if (divisor.equals(f)) {
        result.merge(encode(f), multiplicity, Integer::sum);
      } else {
        factor(divisor, multiplicity, result);
        factor(RING.divide(f, divisor), multiplicity, result);
      }
    }
  }

  /**
   * Factor a nonzero binary encoded polynomial.
   * @param code polynomial
   * @return irreducible factors and multiplicities
   */
  public static Map<Z, Integer> factor(final Z code) {
    if (code.signum() <= 0) {
      throw new IllegalArgumentException("Expected a nonzero binary encoded polynomial");
    }
    final Map<Z, Integer> factors = new TreeMap<>();
    factor(polynomial(code), 1, factors);
    return factors;
  }
}
