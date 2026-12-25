package irvine.oeis.gf;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.transform.EulerTransform;

/**
 * Number of ways to represent an integer as a sum of distinct elements of an increasing sequence.
 * @author Gregory Morse
 */
public class SubsetSumRepresentationSequence extends EulerTransform {

  private final Sequence mParts;
  private final Set<Integer> mAllowed = new HashSet<>();
  private Z mNextPart;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param parts strictly increasing positive parts
   */
  protected SubsetSumRepresentationSequence(final int offset, final Sequence parts) {
    super(offset, 1L);
    mParts = parts;
    mNextPart = mParts.next();
  }

  @Override
  protected Z advance() {
    if (mNextPart != null && Z.valueOf(mN).equals(mNextPart)) {
      mAllowed.add(mN);
      mNextPart = mParts.next();
    }
    // (1+x^k) = (1-x^(2*k))/(1-x^k).
    return Z.valueOf((mAllowed.contains(mN) ? 1 : 0) - ((mN & 1) == 0 && mAllowed.contains(mN / 2) ? 1 : 0));
  }
}
