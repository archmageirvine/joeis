package irvine.oeis.a367;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007504;

/**
 * A367188 a(1) = 1, thereafter a(n) = a(n-1) - A007504(n-1) if positive and novel, else a(n-1) + A007504(n-1).
 * @author Gregory Morse
 */
public class A367188 extends Sequence1 {

  private final A007504 mSums = new A007504();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z sum = mSums.next();
    final Z t = mA.subtract(sum);
    mA = t.signum() > 0 && !mSeen.contains(t) ? t : mA.add(sum);
    mSeen.add(mA);
    return mA;
  }
}
