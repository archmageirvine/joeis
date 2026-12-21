package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfWeighSequence;

/**
 * A331993 Number of semi-lone-child-avoiding rooted semi-identity trees with n unlabeled vertices.
 * @author Gregory Morse
 */
public class A331993 extends SelfWeighSequence {

  private final int mStart;
  private Z mSum = Z.ONE;

  /**
   * Construct the sequence.
   * @param start initial weights excluded from the transform
   */
  protected A331993(final int start) {
    mStart = start;
  }

  /** Construct the sequence. */
  public A331993() {
    this(1);
  }

  @Override
  protected Z term(final Z sets) {
    if (mN <= mStart) {
      return Z.ZERO;
    }
    mSum = mSum.add(mBs.get(mN - 1));
    return mSum.subtract(mTerms.get(mN - 1));
  }

  @Override
  public Z next() {
    final Z t = super.next();
    return mN == 1 ? Z.ONE : t;
  }
}
