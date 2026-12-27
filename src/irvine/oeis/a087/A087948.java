package irvine.oeis.a087;

import java.util.Objects;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087948 Sum of successive remainders in computing euclidean algorithm for (1, -1/sqrt(-n)) has real and imaginary parts equal.
 * Uses exact arithmetic in Q(sqrt(n)).
 * @author Sean A. Irvine
 */
public class A087948 extends Sequence1 {

  private long mN = 0;

  // Sign of c + b*sqrt(n), exactly.
  private static int sign(final Z c, final Z b, final Z n) {
    if (b.signum() == 0) {
      return c.signum();
    }
    if (c.signum() == 0) {
      return b.signum();
    }
    if (b.signum() == c.signum()) {
      return b.signum();
    }
    final int cmp = b.multiply(b).multiply(n).compareTo(c.multiply(c));
    return b.signum() > 0 ? cmp : -cmp;
  }

  // An element a+b*sqrt(n) of Q(sqrt(n)).
  private static class QD {
    final Q mA;
    final Q mB;
    final Z mN;

    QD(final Q a, final Q b, final Z n) {
      mA = a;
      mB = b;
      mN = n;
    }

    QD(final long a, final Z n) {
      this(Q.valueOf(a), Q.ZERO, n);
    }

    QD add(final QD x) {
      return new QD(mA.add(x.mA), mB.add(x.mB), mN);
    }

    QD subtract(final QD x) {
      return new QD(mA.subtract(x.mA), mB.subtract(x.mB), mN);
    }

    QD multiply(final QD x) {
      return new QD(
        mA.multiply(x.mA).add(mB.multiply(x.mB).multiply(Q.valueOf(mN))),
        mA.multiply(x.mB).add(mB.multiply(x.mA)), mN);
    }

    QD divide(final QD x) {
      final Q den = x.mA.multiply(x.mA).subtract(x.mB.multiply(x.mB).multiply(Q.valueOf(mN)));
      return new QD(
        mA.multiply(x.mA).subtract(mB.multiply(x.mB).multiply(Q.valueOf(mN))).divide(den),
        mB.multiply(x.mA).subtract(mA.multiply(x.mB)).divide(den), mN);
    }

    // Exact floor of a+b*sqrt(n).
    Z floor() {
      final Z bigA = mA.num().multiply(mB.den());
      final Z bigB = mB.num().multiply(mA.den());
      final Z bigD = mA.den().multiply(mB.den());

      // Approximation accurate to strictly less than 1.
      final Z t = bigD.multiply(bigB.abs().add(1));
      final Z s = Functions.SQRT.z(mN.multiply(t).multiply(t));
      Z k = floorDiv(bigA.multiply(t).add(bigB.multiply(s)), bigD.multiply(t));

      // Correct the approximation using exact comparisons.
      while (sign(bigA.subtract(k.multiply(bigD)), bigB, mN) < 0) {
        k = k.subtract(1);
      }
      while (sign(bigA.subtract(k.add(Z.ONE).multiply(bigD)), bigB, mN) >= 0) {
        k = k.add(Z.ONE);
      }
      return k;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof QD)) {
        return false;
      }
      final QD x = (QD) obj;
      return mN.equals(x.mN) && mA.equals(x.mA) && mB.equals(x.mB);
    }

    @Override
    public int hashCode() {
      return Objects.hash(mA, mB, mN);
    }
  }

  private static Z floorDiv(final Z a, final Z b) {
    final Z[] qr = a.divideAndRemainder(b);
    return qr[1].signum() < 0 ? qr[0].subtract(1) : qr[0];
  }

  // Complex number with real and imaginary parts in Q(sqrt(n)).
  private static class CQD {
    final QD mRe;
    final QD mIm;
    final Z mN;

    CQD(final QD re, final QD im, final Z n) {
      mRe = re;
      mIm = im;
      mN = n;
    }

    CQD add(final CQD x) {
      return new CQD(mRe.add(x.mRe), mIm.add(x.mIm), mN);
    }

    CQD subtract(final CQD x) {
      return new CQD(mRe.subtract(x.mRe), mIm.subtract(x.mIm), mN);
    }

    CQD multiply(final CQD x) {
      return new CQD(
        mRe.multiply(x.mRe).subtract(mIm.multiply(x.mIm)),
        mRe.multiply(x.mIm).add(mIm.multiply(x.mRe)), mN);
    }

    CQD divide(final CQD x) {
      final QD den = x.mRe.multiply(x.mRe).add(x.mIm.multiply(x.mIm));
      return new CQD(
        mRe.multiply(x.mRe).add(mIm.multiply(x.mIm)).divide(den),
        mIm.multiply(x.mRe).subtract(mRe.multiply(x.mIm)).divide(den), mN);
    }

    CQD reciprocal() {
      return new CQD(new QD(1, mN), new QD(0, mN), mN).divide(this);
    }

    // Gaussian floor: floor(re) + i*floor(im).
    CQD floor() {
      return new CQD(
        new QD(Q.valueOf(mRe.floor()), Q.ZERO, mN),
        new QD(Q.valueOf(mIm.floor()), Q.ZERO, mN), mN);
    }

    boolean same(final CQD x) {
      return mRe.equals(x.mRe) && mIm.equals(x.mIm);
    }
  }

  private static CQD one(final Z n) {
    return new CQD(new QD(1, n), new QD(0, n), n);
  }

  protected boolean negativeBranch() {
    return true;
  }

  /**
   * Test whether n belongs to the sequence.
   */
  private boolean test(final long value) {
    final Z n = Z.valueOf(value);
    final Z m = Functions.SQRT.z(n);

    // sqrt(n)-floor(sqrt(n)).
    if (m.multiply(m).equals(n)) {
      return true;
    }

    // Initial imaginary component.
    final QD imag = negativeBranch()
      ? new QD(Q.valueOf(m.add(Z.ONE)), Q.valueOf(-1), n)
      : new QD(Q.valueOf(m.negate()), Q.ONE, n);
    CQD a = new CQD(new QD(0, n), imag, n).reciprocal();

    // Initial complete quotient after one more iteration.
    a = a.subtract(a.floor()).reciprocal();
    final CQD initial = a;
    CQD p = one(n);
    CQD b = new CQD(new QD(0, n), new QD(0, n), n);
    do {
      p = p.multiply(a);
      b = b.multiply(a).add(a.subtract(a.floor()));
      a = a.subtract(a.floor()).reciprocal();
    } while (!a.same(initial));

    // (1 - m/sqrt(n)) * (1 + b/(p-1) + 1/a - floor(1/a)).
    final CQD invA = a.reciprocal();
    final CQD sum = one(n).add(b.divide(p.subtract(one(n)))).add(invA).subtract(invA.floor());

    // 1 - m/sqrt(n) = 1 - (m/n)*sqrt(n).
    final QD factor = new QD(Q.ONE, new Q(m.negate(), n), n);
    final CQD result = sum.multiply(new CQD(factor, new QD(0, n), n));
    return result.mRe.equals(result.mIm);
  }

  @Override
  public Z next() {
    while (true) {
      if (test(++mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
