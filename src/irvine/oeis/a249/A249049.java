package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a247.A247665;

/**
 * A249049 a(0) = 1; for n &gt;= 1, a(n) is the number of positive integers below the maximum of the first n terms of A247665 that are absent from those terms.
 * @author Gregory Morse
 */
public class A249049 extends AbstractSequence {

  /** Construct the sequence. */
  public A249049() {
    super(0);
  }

  private final Sequence mA = new A247665();
  private Z mMax = Z.ZERO;
  private long mN = -1;
  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mMax = mMax.max(mA.next());
    return mMax.subtract(mN);
  }
}
