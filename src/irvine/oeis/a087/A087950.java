package irvine.oeis.a087;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Conjectural;
import irvine.oeis.Sequence1;

/**
 * A087950 Numerators k for which the partial quotients of the k-CF of sqrt(2) are periodic, where a k-CF is defined as the continued fraction representation having k as the constant numerator: x = q_0 + k/(q_1 + k/(q_2 + k/(q_3 +...))).
 * @author Sean A. Irvine
 */
public class A087950 extends Sequence1 implements Conjectural {

  // Maximum number of complete quotients to examine.
  // 100 is large enough for the known terms of the OEIS Data section
  private static final int MAX_ITERATIONS = 1000;

  private Z mK = Z.ZERO;

  /**
   * Exact representation of (a + b*sqrt(2))/c.
   */
  static class Surd {
    private final Z mA;
    private final Z mB;
    private final Z mC;

    Surd(final Z a, final Z b, final Z c) {
      Z aa = a;
      Z bb = b;
      Z cc = c;

      if (cc.signum() < 0) {
        aa = aa.negate();
        bb = bb.negate();
        cc = cc.negate();
      }

      final Z g = aa.abs().gcd(bb.abs()).gcd(cc);
      mA = aa.divide(g);
      mB = bb.divide(g);
      mC = cc.divide(g);
    }

    @Override
    public int hashCode() {
      return Objects.hash(mA, mB, mC);
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Surd)) {
        return false;
      }
      final Surd other = (Surd) obj;
      return mA.equals(other.mA) && mB.equals(other.mB) && mC.equals(other.mC);
    }
  }

  /**
   * Sign of u + v*sqrt(2), determined exactly.
   */
  private static int sign(final Z u, final Z v) {
    final int su = u.signum();
    final int sv = v.signum();
    if (su == 0) {
      return sv;
    }
    if (sv == 0 || su == sv) {
      return su;
    }
    final int cmp = u.square().compareTo(v.square().multiply2());
    return su > 0 ? cmp : -cmp;
  }

  /**
   * Exact floor of (a + b*sqrt(2))/c.
   */
  static Z floor(final Surd x) {
    Z lo = Z.ZERO;
    Z hi = Z.ONE;

    // Find an upper bound.
    while (sign(x.mA.subtract(hi.multiply(x.mC)), x.mB) >= 0) {
      hi = hi.multiply2();
    }

    // Binary search.
    while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
      final Z mid = lo.add(hi).divide2();
      if (sign(x.mA.subtract(mid.multiply(x.mC)), x.mB) >= 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    return lo;
  }

  /*
   * Compute the next complete quotient:
   * x' = k/(x-floor(x)).
   */
  static Surd next(final Surd x, final Z k) {
    final Z q = floor(x);
    final Z u = x.mA.subtract(q.multiply(x.mC));
    final Z d = u.square().subtract(x.mB.square().multiply(Z.valueOf(2)));
    final Z a = k.multiply(x.mC).multiply(u);
    final Z b = k.multiply(x.mC).multiply(x.mB).negate();
    return new Surd(a, b, d);
  }

  /*
   * Test whether the complete quotients eventually repeat.
   */
  private static boolean isPeriodic(final Z k) {
    // Initially x = sqrt(2).
    Surd x = new Surd(Z.ZERO, Z.ONE, Z.ONE);
    final Set<Surd> seen = new HashSet<>();
    for (int i = 0; i < MAX_ITERATIONS; ++i) {
      if (!seen.add(x)) {
        return true;
      }
      x = next(x, k);
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      mK = mK.add(Z.ONE);
      if (isPeriodic(mK)) {
        return mK;
      }
    }
  }
}
