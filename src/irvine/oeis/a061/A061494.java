package irvine.oeis.a061;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.a042.A042965;

/**
 * A061494 Relative class number h- of cyclotomic field Q(zeta_n) where n runs through positive integers not congruent to 2 (mod 4) [A042965, but omitting the initial 0].
 * @author Gregory Morse
 */
public class A061494 extends A042965 {

  /** Construct the sequence. */
  public A061494() {
    super.next();
  }

  /**
   * Relative class number of a cyclotomic field.
   * @param n conductor
   * @return relative class number
   */
  public static Z relativeClassNumber(final int n) {
    if (n <= 2) {
      return Z.ONE;
    }
    final int phi = Functions.PHI.i(n);
    final int size = phi / 2;
    final int[] units = new int[size];
    for (int a = 1, k = 0; a <= n / 2; ++a) {
      if (Functions.GCD.i(a, n) == 1) {
        units[k++] = a;
      }
    }
    // Project the first Bernoulli sums at each d | n onto characters
    // of conductor exactly d by Mobius inversion on the unit groups.
    // Lifting to modulus n gives each odd character its primitive sum.
    final Z[] sums = new Z[n];
    Arrays.fill(sums, Z.ZERO);
    final Z[] divisors = Jaguar.factor(n).divisors();
    for (final Z div : divisors) {
      final int d = div.intValueExact();
      for (final Z sub : divisors) {
        final int e = sub.intValueExact();
        if (d % e == 0) {
          final int mu = Functions.MOBIUS.i(d / e);
          if (mu != 0) {
            final long scale = (long) mu * Functions.PHI.i(e) * (n / d);
            for (int b = 1; b < d; ++b) {
              if (Functions.GCD.i(b, d) == 1) {
                final Z weight = Z.valueOf(scale).multiply(b);
                for (int a = b % e; a < n; a += e) {
                  sums[a] = sums[a].add(weight);
                }
              }
            }
          }
        }
      }
    }
    // The odd part of the group determinant gives the product in
    // the relative class number formula, up to sign and scaling.
    final DefaultMatrix<Q> matrix = new DefaultMatrix<>(size, size, Q.ZERO);
    for (int i = 0; i < size; ++i) {
      for (int j = 0; j < size; ++j) {
        final int a = (int) ((long) units[i] * units[j] % n);
        matrix.set(i, j, new Q(sums[a].subtract(sums[n - a])));
      }
    }
    final Z det = new MatrixField<>(size, Rationals.SINGLETON).det(matrix).toZ().abs();
    final long roots = (n & 1) == 0 ? n : 2L * n;
    return det.multiply(roots).multiply(Functions.OMEGA.i(n) == 1 ? 1 : 2).divide(Z.valueOf(2L * n * phi).pow(size));
  }

  @Override
  public Z next() {
    return relativeClassNumber(super.next().intValueExact());
  }
}
