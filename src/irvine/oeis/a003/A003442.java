package irvine.oeis.a003;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A003442 Number of nonequivalent dissections of an n-gon into (n-3) polygons by nonintersecting diagonals rooted at a cell up to rotation.
 * @author Sean A. Irvine
 */
public class A003442 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A003442(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A003442() {
    super(4);
  }

  protected static final PolynomialRing<Q> RING = new PolynomialRing<>("y", Rationals.SINGLETON);

  static class VFunction extends MemoryFunction2<Integer, Polynomial<Q>> {
    Z v(final long r, final long s) {
      assert r >= 0;
      if (r == 0) {
        return s == 1 ? Z.ONE : Z.ZERO;
      }
      if (s < r) {
        return Z.ZERO;
      }
      if (r == 1 && s == 1) {
        return Z.ZERO;
      }
      return Binomial.binomial(s - 2, r - 1).multiply(Binomial.binomial(r + s - 1, s)).divide(r);
    }

    @Override
    public Polynomial<Q> compute(final Integer r, final Integer n) {
      final ArrayList<Q> coeff = new ArrayList<>();
      for (int k = 0; k < n; ++k) {
        coeff.add(new Q(v(r, k)));
      }
      return RING.create(coeff);
    }
  }

  protected final VFunction mV = new VFunction();

  // V = x + z V^2 / (1 - V) enumerates branches, with x marking sides and
  // z marking cells. At the root take cycles of at least three branches.
  // For a rotation of order d their period has length >= ceil(3/d).
  static Z rooted(final int r, final int n) {
    if (r <= 0 || n < r + 2) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z divisor : Jaguar.factor(Functions.GCD.i(n, r - 1)).divisors()) {
      final int d = divisor.intValueExact();
      final int s = n / d;
      final int t = (r - 1) / d;
      // Lagrange inversion of sum_{j >= ceil(3/d)} V^j / j.
      sum = sum.add(Binomial.binomial(s + t - 1, t)
        .multiply(Binomial.binomial(s - (d + 2) / d, t)).multiply(Functions.PHI.l(d)));
    }
    return sum.divide(n);
  }

  protected Polynomial<Q> f(final int r, final int n) {
    final Polynomial<Q> p = RING.empty();
    for (int j = 0; j <= n; ++j) {
      p.add(new Q(rooted(r, j)));
    }
    return p;
  }

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return rooted(mN, mN + 3);
  }
}
