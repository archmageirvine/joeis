package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002620;

/**
 * A376450 n in base whose greedy place values are quarter-squares (A002620).
 * @author Gregory Morse
 */
public class A376450 extends Sequence0 {

  private final DirectSequence mBase;
  private final int mFirst;
  private int mDigits;
  private Z mN = Z.NEG_ONE;

  protected A376450(final DirectSequence base, final int first) {
    mBase = base;
    mFirst = first;
    mDigits = first;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    while (mBase.a(mDigits).compareTo(mN) <= 0) {
      ++mDigits;
    }
    Z r = mN;
    Z value = Z.ZERO;
    for (int k = mDigits - 1; k >= mFirst; --k) {
      final Z[] qr = r.divideAndRemainder(mBase.a(k));
      value = value.multiply(10).add(qr[0]);
      r = qr[1];
    }
    return value;
  }

  /** Construct the sequence. */
  public A376450() {
    this(new A002620(), 2);
  }
}
