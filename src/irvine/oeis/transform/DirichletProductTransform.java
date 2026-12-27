package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Coefficients of factors 1 + a(n)/n^s in the product for a given Dirichlet series.
 * @author Gregory Morse
 */
public class DirichletProductTransform extends AbstractSequence {

  private final Sequence mTarget;
  private final boolean mNegate;
  private final List<Z> mCoefficients = new ArrayList<>(List.of(Z.ZERO, Z.ZERO));
  private int mN = 1;

  /**
   * Recover the product factors in increasing order.
   * @param target Dirichlet coefficients starting at n=2; the coefficient at n=1 is implicit
   * @param negate whether to output the coefficients for factors 1 - a(n)/n^s
   */
  protected DirichletProductTransform(final Sequence target, final boolean negate) {
    super(2);
    mTarget = target;
    mNegate = negate;
  }

  private Z contribution(final long remainder, final long[] divisors, final int first) {
    if (first >= divisors.length || divisors[first] > remainder) {
      return Z.ZERO;
    }
    Z total = remainder < mN ? mCoefficients.get((int) remainder) : Z.ZERO;
    for (int j = first; j < divisors.length; ++j) {
      final long d = divisors[j];
      final long q = remainder / d;
      if (q <= d) {
        break;
      }
      if (remainder % d == 0) {
        total = total.add(mCoefficients.get((int) d).multiply(contribution(q, divisors, j + 1)));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final long[] divisors = Arrays.stream(Jaguar.factor(++mN).divisorsSorted()).mapToLong(Z::longValueExact).toArray();
    // Apart from the new singleton factor, each contribution is a
    // factorization into distinct smaller indices in increasing order.
    final Z coefficient = mTarget.next().subtract(contribution(mN, divisors, 1));
    mCoefficients.add(coefficient);
    return mNegate ? coefficient.negate() : coefficient;
  }
}
