package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000045;

/**
 * A340399 a(n) is the least Fibonacci number &gt;= 2^n.
 * @author Gregory Morse
 */
public class A340399 extends Sequence0 {

  private final A000045 mFibonacci = new A000045();
  private final boolean mLast;
  private Z mF = Z.ZERO;
  private int mN = 0;

  protected A340399(final boolean last) {
    mLast = last;
  }

  /** Construct the sequence. */
  public A340399() {
    this(false);
  }

  @Override
  public Z next() {
    final int bits = ++mN;
    while (mF.bitLength() < bits) {
      mF = mFibonacci.next();
    }
    Z result = mF;
    while (mLast && mF.bitLength() == bits) {
      result = mF;
      mF = mFibonacci.next();
    }
    return result;
  }
}
