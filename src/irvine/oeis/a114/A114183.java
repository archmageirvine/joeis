package irvine.oeis.a114;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A114183 a(1) = 1; for n&gt;1, a(n) = floor(sqrt(a(n-1))) if that number is not already in the sequence, otherwise a(n) = 2a(n-1).
 * @author Gregory Morse
 */
public class A114183 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mA;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ONE;
    } else {
      final Z root = mA.sqrt();
      mA = mSeen.contains(root) ? mA.multiply2() : root;
    }
    mSeen.add(mA);
    return mA;
  }
}
