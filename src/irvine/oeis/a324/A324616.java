package irvine.oeis.a324;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A324616 G.f.: Sum_{n&gt;=0} (2^n + q)^n * x^n / (1 + 2^n*q*x)^(n+1), where q = sqrt(2).
 * @author Gregory Morse
 */
public class A324616 extends ImplicitOrdinarySum {

  // Work in Z[q]/(q^2-d), keeping the two components separate.
  private static final class Pair {
    private final Series<Z> mA;
    private final Series<Z> mB;

    private Pair(final Series<Z> a, final Series<Z> b) {
      mA = a;
      mB = b;
    }

    private Pair multiply(final Pair t, final Z d) {
      return new Pair(RING.add(RING.multiply(mA, t.mA), RING.multiply(RING.multiply(mB, t.mB), d)),
        RING.add(RING.multiply(mA, t.mB), RING.multiply(mB, t.mA)));
    }

    private Pair pow(final long n, final Z d) {
      if (n == 1) {
        return this;
      }
      final Pair h = pow(n / 2, d);
      final Pair square = h.multiply(h, d);
      return (n & 1) == 0 ? square : square.multiply(this, d);
    }
  }

  private static Series<Z> term(final long k, final Series<Z> a, final Z d) {
    // Rationalize 1/(1+q*x*a), where a is the k-th power of the base.
    final Series<Z> b = RING.shift(a, 1);
    final Series<Z> den = RING.subtract(RING.one(), RING.multiply(RING.multiply(b, b), d));
    final Pair inv = new Pair(RING.divide(RING.one(), den), RING.divide(RING.negate(b), den));
    final Pair ratio = new Pair(a, RING.one()).multiply(inv, d);
    final Series<Z> t = ratio.pow(k, d).multiply(inv, d).mA;
    // Include the nonconstant part of the k=0 term, after dividing by x.
    return k == 1 ? RING.add(t, RING.divide(RING.monomial(d, 1), RING.subtract(RING.one(), RING.monomial(d, 2)))) : t;
  }

  /**
   * Construct the series.
   * @param d square of the parameter
   * @param constant use 2 instead of the unknown series
   */
  protected A324616(final int d, final boolean constant) {
    super((k, s) -> term(k, constant ? RING.monomial(Z.ONE.shiftLeft(k), 0) : RING.pow(s, k), Z.valueOf(d)));
  }

  /** Construct the sequence. */
  public A324616() {
    this(2, true);
  }
}
