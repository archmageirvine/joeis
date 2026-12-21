package irvine.oeis.a186;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a020.A020914;

/**
 * A186107 Numerator of the frequency of the n-th dropping time in the Collatz iteration.
 * @author Gregory Morse
 */
public class A186107 extends Sequence1 {

  private final A186009 mLengths = new A186009();
  private final A020914 mExponents = new A020914();
  private final boolean mCumulative;
  private final boolean mDenominator;
  private Q mSum = Q.ZERO;

  protected A186107(final boolean cumulative, final boolean denominator) {
    mCumulative = cumulative;
    mDenominator = denominator;
  }

  /** Construct the sequence. */
  public A186107() {
    this(false, false);
  }

  @Override
  public Z next() {
    final Q frequency = new Q(mLengths.next(), Z.ONE.shiftLeft(mExponents.next().longValueExact()));
    mSum = mCumulative ? mSum.add(frequency) : frequency;
    return mDenominator ? mSum.den() : mSum.num();
  }
}
