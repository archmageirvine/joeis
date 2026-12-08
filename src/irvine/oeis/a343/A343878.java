package irvine.oeis.a343;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a342.A342585;

/**
 * A343878 a(n) is the least k such that A342585(k) = n.
 * @author Gregory Morse
 */
public class A343878 extends AbstractSequence {

  /** Construct the sequence. */
  public A343878() {
    super(0);
  }

  private final Sequence mA = new A342585();
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mIndex = Z.ZERO;
  private Z mValue = Z.NEG_ONE;
  @Override
  public Z next() {
    mValue = mValue.add(1);
    while (!mPositions.containsKey(mValue)) {
      mIndex = mIndex.add(1);
      final Z t = mA.next();
      if (t.compareTo(mValue) >= 0) {
        mPositions.putIfAbsent(t, mIndex);
      }
    }
    return mPositions.remove(mValue);
  }
}
