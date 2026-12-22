package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A120292 Absolute value of numerator of determinant of n X n matrix with elements M[i,j] = prime(i)/(1+prime(i)) if i=j and 1 otherwise.
 * @author Gregory Morse
 */
public class A120292 extends Sequence1 implements DirectSequence {

  private Z mPrime = Z.ONE;
  private Z mNumerator = Z.NEG_ONE;
  private Z mDenominator = Z.ONE;

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return new A120292().skip(n - 1).next();
  }

  @Override
  public Z next() {
    mPrime = Functions.NEXT_PRIME.z(mPrime);
    final Z term = mPrime.add(1);
    mNumerator = mNumerator.add(term);
    mDenominator = mDenominator.multiply(term);
    return mNumerator.divide(mNumerator.gcd(mDenominator));
  }
}
