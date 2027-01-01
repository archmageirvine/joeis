package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A210483 Triangle read by rows giving trajectory of k/(2n+1) in Collatz problem, k = 1..2n.
 * @author Gregory Morse
 */
public class A210483 extends Sequence0 {

  private final int mSign;
  private long mN = -1;
  private long mK;

  protected A210483(final int sign) {
    mSign = sign;
  }

  /** Construct the sequence. */
  public A210483() {
    this(1);
  }

  @Override
  public Z next() {
    if (++mK > 2 * mN) {
      ++mN;
      mK = 1;
    }
    return mN == 0 ? Z.ZERO : A210516.steps(mSign * mK, 2 * mN + 1, true);
  }
}
