package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a274.A274650;

/**
 * A308181 Triangle in A274650 read by upwards antidiagonals.
 * @author Gregory Morse
 */
public class A308181 extends Sequence0 {

  private final DirectSequence mTriangle = DirectSequence.create(new A274650());
  private long mDiagonal = -1;
  private long mK = 0;

  @Override
  public Z next() {
    if (2 * ++mK > mDiagonal) {
      ++mDiagonal;
      mK = 0;
    }
    final long n = mDiagonal - mK;
    return mTriangle.a(n * (n + 1) / 2 + mK);
  }
}
