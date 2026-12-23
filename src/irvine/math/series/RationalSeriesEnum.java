package irvine.math.series;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Enumeration of specific rational power series.
 * @author Sean A. Irvine
 */
public enum RationalSeriesEnum {

  // Note: Because SeriesParser uses reflection to find these functions, the names should
  // match common use (up to case). This means for example we use ELLIPTICK rather than
  // ELLIPTIC_K.

  /** exp(x). */
  EXP(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return new Q(Z.ONE, Functions.FACTORIAL.z(n));
    }
  }),
  /** Dedekind eta(x). */
  ETA(new AbstractInfiniteSeries<>() {
    private Series<Q> mEta = SeriesRing.SQ.oneMinusXToTheN(1);
    private long mK = 1;

    @Override
    public Q coeff(final long n) {
      while (n > mK) {
        mEta = SeriesRing.SQ.multiply(mEta, SeriesRing.SQ.oneMinusXToTheN(++mK));
      }
      return mEta.coeff(n);
    }
  }),
  /** log(1+x). */
  LOG1P(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return n == 0 ? Q.ZERO : new Q(Z.NEG_ONE.pow(n + 1), n);
    }
  }),
  /** sin(x). */
  SIN(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? Q.ZERO : new Q(Z.NEG_ONE.pow(n >>> 1), Functions.FACTORIAL.z(n));
    }
  }),
  /** cos(x). */
  COS(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 1 ? Q.ZERO : new Q(Z.NEG_ONE.pow(n >>> 1), Functions.FACTORIAL.z(n));
    }
  }),
  /** tan(x). */
  TAN(SeriesRing.SQ.divide(SIN.s(), COS.s())),
  /** sec(x). */
  SEC(SeriesRing.SQ.divide(SeriesRing.SQ.one(), COS.s())),
  /** x * csc(x). */
  XCSC(SeriesRing.SQ.divide(SeriesRing.SQ.x(), SIN.s())),
  /** x * cot(x). */
  XCOT(SeriesRing.SQ.divide(SeriesRing.SQ.x(), TAN.s())),
  /** asin(x). */
  ASIN(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? Q.ZERO : new Q(Binomial.binomial(n - 1, n / 2), Z.valueOf(n).shiftLeft(n - 1));
    }
  }),
  /** acos(x) - Pi/2. */
  ACOS1(SeriesRing.SQ.negate(ASIN.s())),
  /** atan(x). */
  ATAN(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? Q.ZERO : new Q(((n / 2) & 1) == 0 ? 1 : -1, n);
    }
  }),
  /** sinh(x). */
  SINH(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? Q.ZERO : new Q(1, Functions.FACTORIAL.z(n));
    }
  }),
  /** cosh(x). */
  COSH(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 1 ? Q.ZERO : new Q(1, Functions.FACTORIAL.z(n));
    }
  }),
  /** tanh(x). */
  TANH(SeriesRing.SQ.divide(SINH.s(), COSH.s())),
  /** sech(x). */
  SECH(SeriesRing.SQ.divide(SeriesRing.SQ.one(), COSH.s())),
  /** x * csch(x). */
  XCSCH(SeriesRing.SQ.divide(SeriesRing.SQ.x(), SINH.s())),
  /** x * coth(x). */
  XCOTH(SeriesRing.SQ.divide(SeriesRing.SQ.x(), TANH.s())),
  /** asinh(x). */
  ASINH(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? Q.ZERO : new Q(Binomial.binomial(n - 1, n / 2).multiply(Z.NEG_ONE.pow(n / 2)), Z.valueOf(n).shiftLeft(n - 1));
    }
  }),
  /** atanh(x). */
  ATANH(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? Q.ZERO : new Q(1, n);
    }
  }),
  /** LambertW(x). */
  LAMBERTW(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return new Q(Z.NEG_ONE.pow(n + 1).multiply(Z.valueOf(n).pow(n - 1)), Functions.FACTORIAL.z(n));
    }
  }),
  /** elliptic K(x) multiplied by 2/Pi. */
  ELLIPTICK(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(n / 2).square().shiftLeft(n)).square() : Q.ZERO;
    }
  }),
  /** elliptic E(x) multiplied by 2/Pi. */
  ELLIPTICE(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(n / 2).square().shiftLeft(n)).square().divide(1 - n) : Q.ZERO;
    }
  }),
  /** elliptic D(x) multiplied by 1/Pi. */
  ELLIPTICD(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      final long m = n + 2;
      return (n & 1) == 0 ? new Q(Functions.FACTORIAL.z(m), Functions.FACTORIAL.z(m / 2).square().shiftLeft(m)).square().multiply(m / 2).divide(m - 1) : Q.ZERO;
    }
  }),
  /** theta3(x). */
  THETA3(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return n == 0 ? Q.ONE : Predicates.SQUARE.is(n) ? Q.TWO : Q.ZERO;
    }
  }),
  /** Bessel I0(x). */
  BESSELI0(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 0 ? new Q(Z.ONE, Functions.FACTORIAL.z(n / 2).square().shiftLeft(n)) : Q.ZERO;
    }
  }),
  /** Bessel I1(x). */
  BESSELI1(new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return (n & 1) == 1 ? new Q(Z.ONE, Functions.FACTORIAL.z(n / 2).multiply(Functions.FACTORIAL.z(n / 2 + 1)).shiftLeft(n)) : Q.ZERO;
    }
  }),
  ;

  private final Series<Q> mSeries;

  RationalSeriesEnum(final Series<Q> series) {
    mSeries = series;
  }

  /**
   * Return the actual series.
   * @return series
   */
  public Series<Q> s() {
    return mSeries;
  }

  /**
   * Return the series substituted with another series.
   * @return series
   */
  public Series<Q> s(final Series<Q> t) {
    final SeriesRing<Q> ring = SeriesRing.SQ;
    if (t != ring.x() && t.coeff(0).isZero()) {
      switch (this) {
        case EXP:
        case SIN:
        case COS:
        case SINH:
        case COSH:
          return new TaylorComposition(this, t);
        case TAN:
          return ring.divide(SIN.s(t), COS.s(t));
        case TANH:
          return ring.divide(SINH.s(t), COSH.s(t));
        case SEC:
          return ring.divide(ring.one(), COS.s(t));
        case SECH:
          return ring.divide(ring.one(), COSH.s(t));
        case ATAN:
        case ATANH:
        case ASIN:
        case ASINH:
          // Integrate t'/(1 +/- t^2), taking the square root of the denominator for asin and asinh.
          final Series<Q> square = ring.square(t);
          final Series<Q> d = this == ATAN || this == ASINH ? ring.add(ring.one(), square) : ring.subtract(ring.one(), square);
          return ring.integrate(ring.divide(ring.diff(t), this == ASIN || this == ASINH ? ring.sqrt(d) : d));
        default:
          break;
      }
    }
    return ring.substitute(mSeries, t);
  }
}
