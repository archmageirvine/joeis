package irvine.oeis.a377;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a342.A342042;

/**
 * A377915 a(n) = m means A342042(n) is the m-th term of A377912.
 * @author Gregory Morse
 */
public class A377915 extends Sequence1 {
  private final A342042 mWalk = new A342042();
  private final A377912 mOrdered = new A377912();
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mIndex = Z.ZERO;
  private Z mValue = Z.NEG_ONE;

  @Override
  public Z next() {
    final Z term = mWalk.next();
    while (mValue.compareTo(term) < 0) {
      mValue = mOrdered.next();
      mIndex = mIndex.add(1);
      mPositions.put(mValue, mIndex);
    }
    return mPositions.remove(term);
  }
}
