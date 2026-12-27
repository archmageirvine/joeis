package irvine.oeis.a380;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380314 Numerator of sum of reciprocals of all prime divisors of all positive integers &lt;= n.
 * @author Gregory Morse
 */
public class A380314 extends Sequence1 {

  private final boolean mDenominator;
  private final boolean mSquares;
  private long mN = 0;
  private Q mSum = Q.ZERO;

  protected A380314(final boolean denominator, final boolean squares) {
    mDenominator = denominator;
    mSquares = squares;
  }

  @Override
  public Z next() {
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (mSquares ? d.isSquare() : d.isPrime()) {
        mSum = mSum.add(new Q(1, d));
      }
    }
    return mDenominator ? mSum.den() : mSum.num();
  }

  /** Construct the sequence. */
  public A380314() {
    this(false, false);
  }
}
