package irvine.oeis.a192;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001694;

/**
 * A192636 Powerful sums of two powerful numbers.
 * @author Gregory Morse
 */
public class A192636 extends Sequence1 {
  private final A001694 mPowerful = new A001694();
  private final List<Z> mEarlier = new ArrayList<>();
  private final Set<Z> mSeen = new HashSet<>();

  private boolean isSum(final Z n) {
    for (final Z first : mEarlier) {
      final Z second = n.subtract(first);
      if (first.compareTo(second) > 0) {
        return false;
      }
      if (mSeen.contains(second)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mPowerful.next();
      final boolean sum = isSum(n);
      mEarlier.add(n);
      mSeen.add(n);
      if (sum) {
        return n;
      }
    }
  }
}
