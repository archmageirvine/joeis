package irvine.oeis.a251;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a098.A098550;

/**
 * A251546 a(n) = smallest even number not in {A098550(1), A098550(2), ..., A098550(n)}.
 * @author Gregory Morse
 */
public class A251546 extends AbstractSequence {

  /** Construct the sequence. */
  public A251546() {
    this(2, 2);
  }

  private final Sequence mA = new A098550();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mMissing;
  private final long mStep;
  @Override
  public Z next() {
    mSeen.add(mA.next());
    while (mSeen.remove(mMissing)) {
      mMissing = mMissing.add(mStep);
    }
    return mMissing;
  }

  /**
   * Construct the missing-value sequence on an arithmetic progression.
   * @param first starting value
   * @param step progression step
   */
  protected A251546(final long first, final long step) {
    super(1);
    mMissing = Z.valueOf(first);
    mStep = step;
  }
}
