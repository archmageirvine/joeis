package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005132;

/**
 * A187921 Positions k of addition steps in Recam\u00e1n's sequence where A005132(k-1)&lt;=k.
 * @author Gregory Morse
 */
public class A187921 extends Sequence1 {

  private final A005132 mSeq = new A005132();
  private long mPrev = mSeq.next().longValueExact();
  private long mN = 0;

  /**
   * Test the transition at step k.
   * @param k step number
   * @param prev previous term
   * @param current current term
   * @return whether the step qualifies
   */
  protected boolean accept(final long k, final long prev, final long current) {
    return prev <= k;
  }

  @Override
  public Z next() {
    while (true) {
      final long prev = mPrev;
      mPrev = mSeq.next().longValueExact();
      if (accept(++mN, prev, mPrev)) {
        return Z.valueOf(mN);
      }
    }
  }
}
