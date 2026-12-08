package irvine.oeis.a380;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A380698 a(n) is the number of intervals making up the set {A377091(k), k = 0..n}.
 * @author Gregory Morse
 */
public class A380698 extends AbstractSequence {

  /** Construct the sequence. */
  public A380698() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private final Set<Z> mSeen = new HashSet<>();
  private long mIntervals;
  @Override
  public Z next() {
    final Z value = mA.next();
    mIntervals += 1 - (mSeen.contains(value.subtract(1)) ? 1 : 0) - (mSeen.contains(value.add(1)) ? 1 : 0);
    mSeen.add(value);
    return Z.valueOf(mIntervals);
  }
}
