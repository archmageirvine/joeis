package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Disk invariants of local P^1 x P^1 and local P^2.
 * @author Gregory Morse
 */
public final class DiskWallInvariants {

  private interface Potential {
    Q coefficient(int t, int s, int winding);
  }

  private DiskWallInvariants() {
  }

  private static Z period(final int t, final int s) {
    final long degree = (long) t + s;
    return Binomial.binomial(2 * degree, degree).shiftRight(1).multiply(Binomial.binomial(degree, s).square());
  }

  private static Q[][] radialExponential(final int t, final int s, final long m) {
    // The closed mirror map multiplies both variables by the same series.
    // Radial Lagrange inversion reduces the substitution to one exponential.
    final Q[][] exp = new Q[t + 1][s + 1];
    final Z[][] period = new Z[t + 1][s + 1];
    for (int i = 0; i <= t; ++i) {
      for (int j = 0; j <= s; ++j) {
        period[i][j] = period(i, j);
      }
    }
    exp[0][0] = Q.ONE;
    for (int i = 0; i <= t; ++i) {
      for (int j = 0; j <= s; ++j) {
        if (i != 0 || j != 0) {
          Q sum = Q.ZERO;
          for (int a = 0; a <= i; ++a) {
            for (int b = 0; b <= j; ++b) {
              if (a != 0 || b != 0) {
                sum = sum.add(exp[i - a][j - b].multiply(period[a][b]));
              }
            }
          }
          exp[i][j] = sum.multiply(-m).divide((long) i + j);
        }
      }
    }
    return exp;
  }

  private static Q potential(final int t, final int s, final int winding) {
    final long m = 2L * (t + (long) s) + winding;
    final Q[][] exp = radialExponential(t, s, m);
    // Fang and Liu, Section 6.3, phase I, framing -1 in the AKV orientation.
    Q sum = Q.ZERO;
    for (int i = 0; i <= t; ++i) {
      final Z divisor = Functions.FACTORIAL.z((long) winding + i).multiply(Functions.FACTORIAL.z(i)).multiply(m).multiply(winding);
      for (int j = 0; j <= s; ++j) {
        sum = sum.add(exp[t - i][s - j].multiply(Functions.FACTORIAL.z(2L * (i + (long) j) + winding))
          .divide(divisor.multiply(Functions.FACTORIAL.z(j).square())));
      }
    }
    return sum;
  }

  private static Q outerPotential(final int t, final int s, final int winding) {
    if (t == 0 && s == 0) {
      return new Q(2, (long) winding * winding);
    }
    if (t < winding) {
      return Q.ZERO;
    }
    final long degree = (long) t + s;
    final Q[][] exp = radialExponential(t - winding, s, 2 * degree);
    Q sum = Q.ZERO;
    // The regular root Y satisfies Y^2 - Y + (1-X)(z_t-z_s/X) = 0.
    // Expand 2 log(Y/(1-X)) in the Table 3 normalization before the mirror map.
    for (int i = winding; i <= t; ++i) {
      for (int j = 0; j <= s; ++j) {
        final long d = (long) i + j;
        final Z bare = Binomial.binomial(2 * d, d).multiply(Binomial.binomial(d, j)).multiply(Binomial.binomial(d, (long) winding + j));
        sum = sum.add(exp[t - i][s - j].multiply(bare));
      }
    }
    return sum.divide(degree).divide((winding & 1) == 1 ? winding : -winding);
  }

  private static Q planePotential(final int n, final int winding) {
    final int first = Math.max(0, -winding);
    if (n < first) {
      return Q.ZERO;
    }
    // The local P^2 mirror map uses a single period and open exponent w/3.
    final long m = 3L * n + winding;
    final Q[] exp = new Q[n - first + 1];
    final Z[] period = new Z[exp.length];
    exp[0] = Q.ONE;
    for (int k = 1; k < exp.length; ++k) {
      final Z unsigned = Binomial.binomial(3L * k, k).multiply(Binomial.binomial(2L * k, k)).divide(3);
      period[k] = (k & 1) == 0 ? unsigned : unsigned.negate();
      Q sum = Q.ZERO;
      for (int j = 1; j <= k; ++j) {
        sum = sum.add(exp[k - j].multiply(period[j]));
      }
      exp[k] = sum.multiply(-m).divide(k);
    }
    // Fang and Liu, Section 6.2, phase I, framing 0.
    Q sum = Q.ZERO;
    for (int d = first; d <= n; ++d) {
      final Z divisor = Functions.FACTORIAL.z((long) d + winding).multiply(Functions.FACTORIAL.z(d).square())
        .multiply((d & 1) == 0 ? winding : -winding).multiply(m);
      sum = sum.add(exp[n - d].multiply(Functions.FACTORIAL.z(3L * d + winding)).divide(divisor));
    }
    return sum;
  }

  private static Q primitive(final Potential potential, final int t, final int s, final int winding) {
    Q count = potential.coefficient(t, s, winding);
    // The coefficient of a k-fold cover in the dilogarithm is 1/k^2.
    for (int k = 2; k <= Math.abs(winding); ++k) {
      if (winding % k == 0 && t % k == 0 && s % k == 0) {
        count = count.subtract(primitive(potential, t / k, s / k, winding / k).divide((long) k * k));
      }
    }
    return count;
  }

  private static Z toInteger(final Q count) {
    if (!count.isInteger()) {
      throw new ArithmeticException("Nonintegral disk invariant");
    }
    return count.num();
  }

  /**
   * Return the signed primitive disk invariant of local P^1 x P^1.
   * @param t degree in the first factor
   * @param s degree in the second factor
   * @param winding positive boundary winding number
   * @return the invariant
   */
  public static Z phaseI(final int t, final int s, final int winding) {
    return toInteger(primitive(DiskWallInvariants::potential, t, s, winding));
  }

  /**
   * Return the signed primitive phase-III disk invariant of local P^1 x P^1.
   * @param t degree in the first factor, or negative for a leading zero
   * @param s degree in the second factor
   * @param winding positive boundary winding number
   * @return the invariant
   */
  public static Z phaseIII(final int t, final int s, final int winding) {
    return t < 0 ? Z.ZERO : toInteger(primitive(DiskWallInvariants::outerPotential, t, s, winding));
  }

  /**
   * Return the signed primitive disk invariant of local P^2.
   * @param n degree
   * @param winding nonzero boundary winding number
   * @return the invariant
   */
  public static Z projectivePlane(final int n, final int winding) {
    return toInteger(primitive((t, s, w) -> planePotential(t, w), n, 0, winding));
  }
}
