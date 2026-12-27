package irvine.oeis.a345;

import java.util.function.LongBinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.BezoutCoefficientSum;
import irvine.oeis.Sequence1;

/**
 * A345687 For 1&lt;=x&lt;=n, 1&lt;=y&lt;=n, write gcd(x,y) = u*x+v*y with u,v minimal; a(n) = n^4*s, where s is the population variance of the values of u.
 * @author Gregory Morse
 */
public class A345687 extends Sequence1 {

  private final BezoutCoefficientSum mSum;
  private long mCount = 0;
  private Z mSquares = Z.ZERO;

  protected A345687(final boolean coprime, final LongBinaryOperator function) {
    mSum = new BezoutCoefficientSum(coprime, (u, v) -> {
      final long t = function.applyAsLong(u, v);
      ++mCount;
      mSquares = mSquares.add(Z.valueOf(t).square());
      return t;
    });
  }

  @Override
  public Z next() {
    final Z sum = mSum.next();
    return mSquares.multiply(mCount).subtract(sum.square());
  }

  /** Construct the sequence. */
  public A345687() {
    this(false, (u, v) -> u);
  }
}
