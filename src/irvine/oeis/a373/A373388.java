package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a205.A205497;

/**
 * A373388 Alternating row sums of the Eulerian zig-zag number triangle A205497.
 * @author Gregory Morse
 */
public class A373388 extends Sequence0 {

  private final A205497 mTriangle = new A205497();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // The singleton polynomial in the defining recurrence is x,
    // whereas the normalized triangle starts with constant rows.
    final Z sum = mTriangle.paritySum(mN, 0).subtract(mTriangle.paritySum(mN, 1));
    return mN == 1 ? sum.negate() : sum;
  }
}
