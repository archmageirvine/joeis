package irvine.oeis.a379;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A379068 Absolute value of smallest (in magnitude) missing negative number after A377091(n) has been found.
 * @author Gregory Morse
 */
public class A379068 extends AbstractSequence {

  /** Construct the sequence. */
  public A379068() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mMissing = Z.ONE;
  @Override
  public Z next() {
    mSeen.add(mA.next());
    while (mSeen.remove(mMissing.negate())) {
      mMissing = mMissing.add(1);
    }
    return mMissing;
  }
}
