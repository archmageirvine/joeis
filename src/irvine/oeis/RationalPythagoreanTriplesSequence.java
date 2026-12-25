package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * One component of the positive solutions of c^2 = a^2 + b^2 + (p/q)*a*b,
 * in lexicographic order with a at most b.
 * @author Gregory Morse
 */
public class RationalPythagoreanTriplesSequence extends AbstractSequence {

  private final int mNumerator;
  private final long mScale;
  private final Z mDiscriminant;
  private final boolean mPrimitive;
  private final int mComponent;
  private final Deque<Z> mPending = new ArrayDeque<>();
  private Z mA = Z.ZERO;

  /**
   * Construct the sequence for a nondegenerate ratio.
   * @param offset first sequence index
   * @param numerator ratio numerator
   * @param denominator positive ratio denominator
   * @param primitive whether to require coprimality
   * @param component 0, 1 or 2 for a, b or c
   */
  protected RationalPythagoreanTriplesSequence(final int offset, final int numerator, final int denominator,
                                                final boolean primitive, final int component) {
    super(offset);
    mNumerator = numerator;
    mScale = 4L * denominator;
    mDiscriminant = Z.valueOf(numerator).square().subtract(Z.valueOf(2L * denominator).square());
    mPrimitive = primitive;
    mComponent = component;
  }

  private void add(final Map<Z, Z> candidates, final Z d, final Z x) {
    final Z y = d.divide(x);
    final Z[] c = y.subtract(x).divideAndRemainder(Z.valueOf(mScale));
    if (c[1].isZero() && c[0].signum() > 0) {
      final Z[] b = x.add(y).subtract(mA.multiply(2L * mNumerator)).divideAndRemainder(Z.valueOf(mScale));
      if (b[1].isZero() && b[0].compareTo(mA) >= 0
        && (!mPrimitive || Z.ONE.equals(mA.gcd(b[0]).gcd(c[0])))) {
        candidates.put(b[0], c[0]);
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      mA = mA.add(1);
      // (2*q*b + p*a - 2*q*c)(2*q*b + p*a + 2*q*c) = (p^2 - 4*q^2)*a^2.
      final Z discriminant = mDiscriminant.multiply(mA.square());
      final Map<Z, Z> candidates = new TreeMap<>();
      for (final Z x : Jaguar.factor(discriminant.abs()).divisors()) {
        add(candidates, discriminant, x);
        add(candidates, discriminant, x.negate());
      }
      for (final Map.Entry<Z, Z> entry : candidates.entrySet()) {
        mPending.add(mComponent == 0 ? mA : mComponent == 1 ? entry.getKey() : entry.getValue());
      }
    }
    return mPending.removeFirst();
  }
}
