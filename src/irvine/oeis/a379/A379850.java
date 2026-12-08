package irvine.oeis.a379;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a377.A377091;

/**
 * A379850 a(n) is the number of integers (positive or negative) v that appears in the set {A377091(k), k = 0..n} without -v appearing in it.
 * without -v appearing in it.
 * @author Gregory Morse
 */
public class A379850 extends AbstractSequence {

  /** Construct the sequence. */
  public A379850() {
    super(0);
  }

  private final Sequence mA = new A377091();
  private final Set<Z> mSeen = new HashSet<>();
  @Override
  public Z next() {
    final Z value = mA.next();
    if (!value.isZero() && !mSeen.remove(value.negate())) {
      mSeen.add(value);
    }
    return Z.valueOf(mSeen.size());
  }
}
