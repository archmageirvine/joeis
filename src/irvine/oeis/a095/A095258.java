package irvine.oeis.a095;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095258 a(n+1) is the smallest divisor of (2 + sum of first n terms) but not occurring earlier; a(1) = 1.
 * @author Gregory Morse
 */
public class A095258 extends Sequence1 {

  protected final Set<Z> mSeen = new HashSet<>();
  protected Z mSum = Z.TWO;

  @Override
  public Z next() {
    for (final Z d : Jaguar.factor(mSum).divisorsSorted()) {
      if (mSeen.add(d)) {
        mSum = mSum.add(d);
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
