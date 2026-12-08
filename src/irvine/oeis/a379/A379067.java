package irvine.oeis.a379;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A379067 Smallest missing positive number after A377091(n) has been found.
 * @author Gregory Morse
 */
public class A379067 extends AbstractSequence {

  /** Construct the sequence. */
  public A379067() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mMissing = Z.ONE;
  @Override
  public Z next() {
    mSeen.add(mA.next());
    while (mSeen.remove(mMissing)) {
      mMissing = mMissing.add(1);
    }
    return mMissing;
  }
}
