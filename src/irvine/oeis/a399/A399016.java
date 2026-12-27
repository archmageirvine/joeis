package irvine.oeis.a399;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A399016 Numbers that can be obtained by concatenating the decimal representations of x, y, and x/y for x &gt;= 1 and y a divisor of x.
 * @author Gregory Morse
 */
public class A399016 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mX = Z.ONE;

  private Z lowerBound() {
    // The total number of digits of y and x/y is at least that of x.
    return mX.multiply(Z.TEN.pow(Math.max(2, mX.toString().length())));
  }

  @Override
  public Z next() {
    while (mPending.isEmpty() || lowerBound().compareTo(mPending.first()) <= 0) {
      for (final Z y : Jaguar.factor(mX).divisors()) {
        mPending.add(new Z(mX.toString() + y + mX.divide(y)));
      }
      mX = mX.add(1);
    }
    return mPending.pollFirst();
  }
}
