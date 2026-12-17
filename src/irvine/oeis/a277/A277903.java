package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000123;

/**
 * A277903 a(n) = the least k such that A000123(k) &gt;= n.
 * @author Gregory Morse
 */
public class A277903 extends Sequence1 {

  private final Sequence mSeq;
  private Z mN = Z.ZERO;
  private Z mBound = Z.ZERO;
  private long mK = -1;

  /**
   * Construct the sequence.
   * @param seq increasing sequence of upper bounds
   */
  protected A277903(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A277903() {
    this(new A000123());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    while (mN.compareTo(mBound) > 0) {
      mBound = mSeq.next();
      ++mK;
    }
    return Z.valueOf(mK);
  }
}
