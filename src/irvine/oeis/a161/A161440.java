package irvine.oeis.a161;
// manually 2021-06-23

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a160.A160700;

/**
 * A161440 Numbers m such that A160700(m) = 0.
 * @author Georg Fischer
 */
public class A161440 extends Sequence1 {

  private final A160700 mSeq = new A160700();
  private final Z mParm;
  private long mK = -1;

  /** Construct the sequence. */
  public A161440() {
    this(0);
  }

  /**
   * Construct the sequence.
   * @param parm target value of A160700
   */
  public A161440(final int parm) {
    mParm = Z.valueOf(parm);
  }

  @Override
  public Z next() {
    do {
      ++mK;
    } while (!mParm.equals(mSeq.next()));
    return Z.valueOf(mK);
  }
}
