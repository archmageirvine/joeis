package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * One coordinate of the positive solutions of <code>c^2 = a^2 + b^2 + (p/q)*a*b</code>,
 * ordered by increasing <code>a</code> and then increasing <code>b</code>, with <code>a &lt;= b</code>.
 * @author Gregory Morse
 */
public class RationalPythagoreanTripleSequence extends Sequence1 {

  private final int mCoordinate;
  private final boolean mPrimitive;
  private final Z mNumerator;
  private final Z mDenominator;
  private final Z mDiscriminant;
  private Z mA = Z.ZERO;
  private Iterator<Z[]> mTriples = Collections.emptyIterator();

  /**
   * Construct the selected coordinate sequence.
   * @param coordinate 0 for the first leg, 1 for the second leg, 2 for the third side
   * @param numerator numerator of the cross-term coefficient
   * @param denominator positive denominator of the cross-term coefficient
   * @param primitive count only triples with greatest common divisor 1
   */
  public RationalPythagoreanTripleSequence(final int coordinate, final int numerator,
                                           final int denominator, final boolean primitive) {
    if (coordinate < 0 || coordinate > 2 || denominator <= 0) {
      throw new IllegalArgumentException();
    }
    mCoordinate = coordinate;
    mNumerator = Z.valueOf(numerator);
    final Z twiceDenominator = Z.valueOf(denominator).multiply2();
    mDenominator = twiceDenominator.multiply2();
    mPrimitive = primitive;
    mDiscriminant = twiceDenominator.square().subtract(mNumerator.square());
    if (mDiscriminant.isZero()) {
      throw new IllegalArgumentException();
    }
  }

  private void append(final List<Z[]> triples, final Z a, final Z twicePa, final Z u, final Z v) {
    final Z[] c = u.add(v).divideAndRemainder(mDenominator);
    if (c[1].isZero() && c[0].signum() > 0) {
      final Z[] b = v.subtract(u).subtract(twicePa).divideAndRemainder(mDenominator);
      if (b[1].isZero() && b[0].compareTo(a) >= 0
        && (!mPrimitive || a.gcd(b[0]).gcd(c[0]).equals(Z.ONE))) {
        triples.add(new Z[] {a, b[0], c[0]});
      }
    }
  }

  List<Z[]> triples(final Z a) {
    final Z twicePa = mNumerator.multiply(a).multiply2();
    final Z product = mDiscriminant.abs().multiply(a.square());
    final List<Z[]> triples = new ArrayList<>();
    // (2*q*c - (2*q*b+p*a)) * (2*q*c + (2*q*b+p*a)) = (4*q*q-p*p)*a*a.
    // All signed factor pairs with positive sum give candidates, with no bound on b.
    for (final Z d : Jaguar.factor(product).divisors()) {
      final Z other = product.divide(d);
      if (mDiscriminant.signum() > 0) {
        append(triples, a, twicePa, d, other);
      } else {
        append(triples, a, twicePa, d, other.negate());
        append(triples, a, twicePa, d.negate(), other);
      }
    }
    triples.sort(Comparator.comparing(t -> t[1]));
    return triples;
  }

  @Override
  public Z next() {
    while (!mTriples.hasNext()) {
      mA = mA.add(1);
      mTriples = triples(mA).iterator();
    }
    return mTriples.next()[mCoordinate];
  }
}
