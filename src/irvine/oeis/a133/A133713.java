package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.gf.MinimalCoverCounts;

/**
 * A133713 Array read by antidiagonals, giving the sizes pi_l(c_l(m,n)) of minimal covers (see reference for precise definition).
 * @author Gregory Morse
 */
public class A133713 extends AbstractSequence {

  private final MinimalCoverCounts mCounts = new MinimalCoverCounts();
  private int mDiagonal = 2;
  private int mC;

  @Override
  public Z next() {
    final Z term = mCounts.coefficient(mDiagonal - mC, mC);
    if (++mC > mDiagonal - 2) {
      ++mDiagonal;
      mC = 0;
    }
    return term;
  }

  /** Construct the sequence. */
  public A133713() {
    super(2);
  }
}
