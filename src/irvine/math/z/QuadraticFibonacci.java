package irvine.math.z;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.api.Matrix;
import irvine.math.function.Functions;
import irvine.math.group.IntegersMod;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;

/**
 * Ranks and periods of U(n+2) = k U(n+1) + U(n), U(0)=0, U(1)=1.
 * @author Gregory Morse
 */
public final class QuadraticFibonacci {

  private QuadraticFibonacci() {
  }

  /**
   * Compute a term modulo a positive integer.
   * @param k recurrence coefficient
   * @param n nonnegative index
   * @param modulus positive modulus
   * @return the residue of U(n)
   */
  public static Z residue(final int k, final Z n, final Z modulus) {
    if (modulus.isOne()) {
      return Z.ZERO;
    }
    final MatrixRing<Z> ring = new MatrixRing<>(2, new IntegersMod(modulus));
    final Matrix<Z> step = new DefaultMatrix<>(new Z[][] {{Z.valueOf(k), Z.ONE}, {Z.ONE, Z.ZERO}}, Z.ZERO);
    return ring.pow(step, n).get(0, 1).mod(modulus);
  }

  /**
   * Return the Legendre symbol of the discriminant at an odd prime.
   * @param k recurrence coefficient
   * @param p odd prime
   * @return the Legendre symbol
   */
  public static int discriminantSymbol(final int k, final Z p) {
    return Functions.JACOBI.i(Z.valueOf(k).square().add(4), p);
  }

  /**
   * Compute the first positive zero index modulo a prime.
   * @param k recurrence coefficient
   * @param p prime modulus
   * @return the rank
   */
  public static Z primeRank(final int k, final Z p) {
    if (Z.TWO.equals(p)) {
      return (k & 1) == 0 ? Z.TWO : Z.THREE;
    }
    final int symbol = discriminantSymbol(k, p);
    if (symbol == 0) {
      return p; // A double root gives U(n) = n times a unit.
    }
    // The rank is the order of the quotient of the two roots.
    Z r = p.subtract(symbol);
    for (final Z q : Jaguar.factor(r).toZArray()) {
      while (r.mod(q).isZero()) {
        final Z next = r.divide(q);
        if (!residue(k, next, p).isZero()) {
          break;
        }
        r = next;
      }
    }
    return r;
  }

  /**
   * Compute the first positive zero index modulo p^e.
   * @param k recurrence coefficient
   * @param p prime base
   * @param e positive exponent
   * @return the rank
   */
  public static Z primePowerRank(final int k, final Z p, final int e) {
    Z r = primeRank(k, p);
    if (e == 1) {
      return r;
    }
    final Z modulus = p.pow(e);
    Z u = residue(k, r, modulus);
    if (Z.TWO.equals(p) && !u.isZero()) {
      // Take one lift explicitly; subsequent doublings start at valuation >= 2.
      r = r.multiply2();
      u = residue(k, r, modulus);
    }
    if (u.isZero()) {
      return r;
    }
    int v = 0;
    do {
      u = u.divide(p);
      ++v;
    } while (u.mod(p).isZero());
    // Multiplying the index by p increases this valuation by exactly one.
    return r.multiply(p.pow(e - v));
  }

  /**
   * Compute the rank modulo a positive integer raised to a positive power.
   * @param k recurrence coefficient
   * @param modulus positive base
   * @param exponent positive power
   * @return the rank
   */
  public static Z rank(final int k, final Z modulus, final int exponent) {
    return rank(k, Jaguar.factor(modulus), exponent);
  }

  private static Z rank(final int k, final FactorSequence fs, final int exponent) {
    Z r = Z.ONE;
    for (final Z p : fs.toZArray()) {
      r = r.lcm(primePowerRank(k, p, Math.multiplyExact(exponent, fs.getExponent(p))));
    }
    return r;
  }

  private static int scalarOrder(final int k, final Z modulus, final Z rank) {
    if (modulus.isOne()) {
      return 1;
    }
    final Z u = residue(k, rank.add(1), modulus);
    // The rank power of the companion matrix is scalar, with determinant +/-1.
    return u.isOne() ? 1 : u.square().mod(modulus).isOne() ? 2 : 4;
  }

  /**
   * Compute the period of the sequence modulo a positive integer.
   * @param k recurrence coefficient
   * @param modulus positive modulus
   * @return the period
   */
  public static Z period(final int k, final Z modulus) {
    final Z r = rank(k, modulus, 1);
    return r.multiply(scalarOrder(k, modulus, r));
  }

  /**
   * Count zeros in one full period.
   * @param k recurrence coefficient
   * @param modulus positive modulus
   * @return the number of zeros
   */
  public static Z zeros(final int k, final Z modulus) {
    return Z.valueOf(scalarOrder(k, modulus, rank(k, modulus, 1)));
  }

  /**
   * Divide the period modulo n^2 by the period modulo n.
   * @param k recurrence coefficient
   * @param n positive base
   * @return the period quotient
   */
  public static Z periodGrowth(final int k, final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z r = rank(k, fs, 1);
    final Z s = rank(k, fs, 2);
    return s.multiply(scalarOrder(k, n.square(), s)).divide(r.multiply(scalarOrder(k, n, r)));
  }
}
