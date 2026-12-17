package irvine.math.cr;

import java.util.HashMap;

import irvine.math.function.Functions;
import irvine.math.q.BernoulliSequence;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Compute the zeta function.
 * @author Sean A. Irvine
 */
public final class Zeta {

  private Zeta() { }

  private static final ComputableReals REALS = ComputableReals.SINGLETON;
  private static final BernoulliSequence BERNOULLI = new BernoulliSequence(0);
  private static final HashMap<Integer, CR> ZETA_CACHE = new HashMap<>();

  // Euler's transformation of eta(s). After n differences the remainder
  // is bounded by 2^-n: the differences of 1/k^s are moments on [0,1].
  // Collect the coefficient of each 1/k^s before doing any divisions.
  static CR acceleratedZeta(final int s) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision > 0) {
          return Z.ZERO;
        }
        // zeta(s) - 1 <= 2^-s * (1 + 2/(s-1)).
        if (s > 2L - precision) {
          return Z.ONE.shiftLeft(-precision);
        }
        // Allow one unit of truncation per summand and eta's scale factor.
        final int guard = 40 - Integer.numberOfLeadingZeros(-precision + 1);
        final int n = guard - precision;
        Z weight = Z.ONE.shiftLeft(n);
        Z choose = Z.ONE;
        Z sum = Z.ZERO;
        for (int k = 1; k <= n; ++k) {
          weight = weight.subtract(choose);
          sum = sum.signedAdd((k & 1) != 0, weight.divide(Z.valueOf(k).pow(s)));
          choose = choose.multiply(n - k + 1).divide(k);
        }
        // Divide eta(s) by 1 - 2^(1-s).
        return scale(sum.add(sum.divide(Z.ONE.shiftLeft(s - 1).subtract(1))), -guard);
      }
    };
  }

  private static final CR ZETA3 = new CR() {
    @Override
    protected Z approximate(final int p) {
      // Amdeberhan and Zeilberger
      // zeta(3) = (1/64) * Sum_{k >= 0} (-)^k * k!^10 * (205*k^2+250*k+77) / (2*k+1)!^5
      // Formula asymptotically gives just over 3 digits of accuracy per term
      if (p >= 1) {
        return Z.ZERO;
      }
      Z kf0 = Z.ONE;  // k!
      Z kf1 = Z.ONE;  // (2k+1)!
      Z currentSum = Z.ZERO;
      Z currentTerm;
      long k = -1;
      do {
        if (++k > 0) {
          kf0 = kf0.multiply(k);
          kf1 = kf1.multiply(2 * k).multiply(2 * k + 1);
        }
        final Z num = kf0.pow(10).multiply(Z.valueOf(205 * k + 250).multiply(k).add(77));
        final Z den = kf1.pow(5);
        currentTerm = scale(num, -p).divide(den);
        currentSum = currentSum.signedAdd((k & 1) == 0, currentTerm);
      } while (!currentTerm.isZero());
      return currentSum.shiftRight(6);  // / 64
    }
  };

  /**
   * Zeta function.
   * @param nn argument
   * @return zeta function
   */
  public static CR zeta(final long nn) {
    final int n = (int) nn;
    final CR res = ZETA_CACHE.get(n);
    if (res != null) {
      return res;
    }
    final CR r;
    if ((n & 1) == 1) {
      if (n == 3) {
        r = ZETA3; // we have a comparatively "fast" implementation for this
      } else if (n <= 1) {
        throw new ArithmeticException("Expected an integer greater than one");
      } else {
        r = acceleratedZeta(n);
      }
    } else {
      final Q q = BERNOULLI.get(n).divide(2).divide(Functions.FACTORIAL.z(n));
      final CR cr = REALS.pow(CR.PI.multiply(CR.TWO), n).multiply(q);
      r = (n & 2) == 0 ? cr.negate() : cr;
    }
    ZETA_CACHE.put(n, r);
    return r;
  }

  /**
   * Compute the <code>zetap</code> function at an integer.
   * @param n integer
   * @return <code>zetap(n)</code>
   */
  public static CR zetap(final int n) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 0) {
          return Z.ZERO;
        }
        Z sum = Z.ZERO;
        int k = 0;
        while (true) {
          final long n1 = ++k;
          final int m = Functions.MOBIUS.i(n1);
          if (m != 0) {
            final Z t = zeta((long) n * k).log().divide(CR.valueOf(k)).getApprox(precision);
            if (t.isZero()) {
              break;
            }
            sum = sum.signedAdd(m == 1, t);
          }
        }
        return sum;
      }
    };
  }

  /**
   * Compute the Hurwitz zeta function.
   * @param s order
   * @param x value
   * @return zeta function
   */
  public static CR zetaHurwitz(final int s, final CR x) {
    // e.g. for A294967, A258815
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        Z sum = Z.ZERO;
        int k = -1;
        while (true) {
          ++k;
          // Note: this is pretty slow, but care is needed with the precision because of the
          // size of b. zetaHurwitz(64, 3/4) is an interesting test.
          final Z b = Binomial.binomial(s + k - 1, k);
          final Z t = zeta(s + k).multiply(x.pow(k).multiply(b)).getApprox(precision);
          //final int extra = b.bitLength();
          //final Z t = x.pow(k).getApprox(precision - extra).multiply(b).multiply(zeta(s + k).getApprox(precision)).shiftRight(-precision + extra);
          if (t.isZero()) {
            break;
          }
          sum = sum.signedAdd((k & 1) == 0, t);
        }
        return sum;
      }
    }.add(x.pow(s).inverse());
  }

  /**
   * Compute the Hurwitz zeta function.
   * @param s order
   * @param x value
   * @return zeta function
   */
  public static CR zetaHurwitz(final int s, final Q x) {
    // e.g. for A294967, A258815
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        Z sum = Z.ZERO;
        int k = -1;
        while (true) {
          ++k;
          final Z b = Binomial.binomial(s + k - 1, k);
          final Q c = x.pow(k).multiply(b);
          final Z t = zeta(s + k).multiply(c).getApprox(precision);
          //final int extra = b.bitLength();
          //final Z t = x.pow(k).getApprox(precision - extra).multiply(b).multiply(zeta(s + k).getApprox(precision)).shiftRight(-precision + extra);
          if (t.isZero()) {
            break;
          }
          sum = sum.signedAdd((k & 1) == 0, t);
        }
        return sum;
      }
    }.add(CR.valueOf(x.pow(s).reciprocal()));
  }

//  /**
//   * Compute the Hurwitz zeta function.
//   * @param s order
//   * @param x value
//   * @return zeta function
//   */
//  public static CR zetaHurwitz2(final int s, final CR x) {
//    // e.g. for A294967, A258815
//    final CR x1 = x.add(CR.ONE);
//    return new CR() {
//      @Override
//      protected Z approximate(final int precision) {
//        Z sum = Z.ZERO;
//        int k = 0;
//        final int opPrec = precision - 0;
//        while (true) {
//          ++k;
//          final Z v = Binomial.binomial(s + 2L * k, s - 1);
//          final Q b = BERNOULLI.get(2L * k).multiply(2L * k + 1);
//          final Z u = x1.pow(s + 2L * k + 1).inverse().getApprox(opPrec);
//          final Z t = b.multiply(v).multiply(u).toZ();
////          System.out.println("k was " + k + " precision = " + opPrec);
////          System.out.println("binomial " + v);
//          System.out.println("u " + u + " (k=" + k + ")");
////          System.out.println("B=" + b);
//          if (t.isZero()) {
//            break;
//          }
//          sum = sum.add(t);
//        }
//        return sum.shiftRight(0);
//      }
//    }.add(x.pow(s).inverse()).add(CR.HALF.add(x1.divide(CR.valueOf(s - 1))).divide(x1.pow(s)));
//  }
}
