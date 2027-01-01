package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A136588 a(n) = Sum_{k=0..n} A136595(n,k)*n^k.
 * @author Gregory Morse
 */
public class A136588 extends Sequence0 {

  private final A136595 mA = new A136595();
  private final int mShift;
  private int mN = -1;

  protected A136588(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A136588() {
    this(0);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    Z power = Z.ONE;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mA.next().multiply(power));
      power = power.multiply(mN + mShift);
    }
    return sum;
  }
}
