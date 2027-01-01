package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A384046 Triangle in which the n-th row gives the numbers from 1 to n whose largest divisor that is a unitary divisor of n is 1.
 * @author Gregory Morse
 */
public class A384046 extends Sequence1 {

  private final Sequence mSeq;
  private long mN = 0;
  private long mK = 0;

  protected A384046(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A384046() {
    this(new A384047());
  }

  @Override
  public Z next() {
    while (true) {
      if (++mK > mN) {
        ++mN;
        mK = 1;
      }
      if (mSeq.next().equals(Z.ONE)) {
        return Z.valueOf(mK);
      }
    }
  }
}
