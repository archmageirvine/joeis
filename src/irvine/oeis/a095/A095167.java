package irvine.oeis.a095;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095167 Triangle read by rows in which the n-th row contains n numbers noncoprime to n and not occurring in earlier rows.
 * @author Gregory Morse
 */
public class A095167 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN;
  private int mK;
  private int mCandidate;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
      mCandidate = 0;
    }
    do {
      mCandidate = mUsed.nextClearBit(mCandidate + 1);
    } while (mN > 1 && Functions.GCD.i(mCandidate, mN) == 1);
    mUsed.set(mCandidate);
    return Z.valueOf(mCandidate);
  }
}
