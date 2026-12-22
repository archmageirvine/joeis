package irvine.oeis.prime;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Numbers newly deleted at successive steps of a finite sieve of Eratosthenes.
 * @author Gregory Morse
 */
public class SieveDeletionSequence extends Sequence1 {

  private final int mLimit;
  private final BitSet mComposite = new BitSet();
  private int mP = 1;

  /**
   * Construct the sieve.
   * @param limit largest included integer
   */
  public SieveDeletionSequence(final int limit) {
    mLimit = limit;
  }

  @Override
  public Z next() {
    final int p = mComposite.nextClearBit(mP + 1);
    if (p > mLimit / p) {
      return null;
    }
    mP = p;
    int total = 0;
    for (long j = (long) p * p; j <= mLimit; j += p) {
      final int k = (int) j;
      if (!mComposite.get(k)) {
        mComposite.set(k);
        ++total;
      }
    }
    return Z.valueOf(total);
  }
}
