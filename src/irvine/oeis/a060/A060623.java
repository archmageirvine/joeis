package irvine.oeis.a060;

import java.util.HashSet;
import java.util.Map;

import irvine.math.z.Z;

/**
 * A060623 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here the codimension D-d is equal to 5 and d varies.
 * @author Georg Fischer
 */
public class A060623 extends A060624 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private String[] mKeys;

  @Override
  protected long weight(final Map<String, Integer> signs) {
    // All tilings have the same coordinates. A flip changes just one sign.
    if (mKeys == null) {
      mKeys = signs.keySet().toArray(new String[0]);
    }
    Z mask = Z.ZERO;
    for (int k = 0; k < mKeys.length; ++k) {
      if (signs.get(mKeys[k]) > 0) {
        mask = mask.setBit(k);
      }
    }
    long count = 0;
    for (int k = 0; k < mKeys.length; ++k) {
      if (mSeen.contains(mask.flipBit(k))) {
        ++count;
      }
    }
    mSeen.add(mask);
    return count;
  }

  @Override
  public Z next() {
    mKeys = null;
    final Z result = super.next();
    mSeen.clear();
    return result;
  }
}
