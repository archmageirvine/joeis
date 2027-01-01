package irvine.oeis.a356;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A356776 a(n) = coefficient in the power series expansion of A(x) = Sum_{n=-oo..+oo} x^n * (1-x)^n * ((1-x)^n + x^n)^n.
 * @author Gregory Morse
 */
public class A356776 extends Sequence0 {

  private static final class Term {
    private final long mExponent;
    private Z mValue;
    private long mDegree = 0;

    private Term(final long exponent, final Z value) {
      mExponent = exponent;
      mValue = value;
    }

    private Z next() {
      final Z res = mValue;
      mValue = mValue.multiply(mDegree - mExponent).divide(++mDegree);
      return res;
    }
  }

  private final List<Term> mTerms = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    // At degree n insert the new shifted multiples of (1-x)^e.
    ++mN;
    if (mN == 0) {
      mTerms.add(new Term(0, Z.ONE));
    }
    for (int k = 1; k <= Math.max(1, mN); ++k) {
      if (mN % k == 0) {
        final int j = mN / k - 1;
        if (j >= 0 && j <= k) {
          mTerms.add(new Term(k * (k + 1L - j), Binomial.binomial(k, j)));
        }
        final int i = mN / k - k + 1;
        if (i >= 0) {
          mTerms.add(new Term(-k * (i + 1L), Binomial.binomial(-k, i)));
        }
      }
    }
    Z sum = Z.ZERO;
    for (final Term t : mTerms) {
      sum = sum.add(t.next());
    }
    mTerms.removeIf(t -> t.mValue.isZero());
    return sum;
  }
}
