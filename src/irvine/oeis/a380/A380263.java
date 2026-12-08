package irvine.oeis.a380;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A380263 a(n) is the minimum number of elements to add to the set {A377091(k), k = 0..n} in order to obtain an integer interval.
 * integer interval.
 * @author Gregory Morse
 */
public class A380263 extends AbstractSequence {

  /** Construct the sequence. */
  public A380263() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mMin = Z.ZERO;
  private Z mMax = Z.ZERO;
  @Override
  public Z next() {
    final Z value = mA.next();
    mSeen.add(value);
    mMin = mMin.min(value);
    mMax = mMax.max(value);
    return mMax.subtract(mMin).add(1).subtract(mSeen.size());
  }
}
