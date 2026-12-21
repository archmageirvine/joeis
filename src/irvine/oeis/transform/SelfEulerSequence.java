package irvine.oeis.transform;

import irvine.math.z.Z;

/**
 * Sequences defined recursively from earlier terms of their own Euler transform.
 * @author Gregory Morse
 */
public abstract class SelfEulerSequence extends EulerTransform {

  /**
   * Construct the sequence.
   * @param offset index of the first term
   * @param prefix terms preceding the recurrence
   */
  protected SelfEulerSequence(final int offset, final Z... prefix) {
    super(offset);
    mPreTerms = prefix;
  }

  @Override
  protected abstract Z advance();

  @Override
  public Z next() {
    final Z transformed = super.next();
    return mN == 0 ? transformed : mAs.get(mN);
  }
}
