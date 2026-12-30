package irvine.oeis.a098;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A098779 Smallest number not occurring earlier having in its decimal representation no digit in common with n.
 * @author Gregory Morse
 */
public class A098779 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ZERO;
  private int mN = 0;

  @Override
  public Z next() {
    // At 123456789 only digits equal to zero are available, and 0 is used.
    if (mN >= 123456788) {
      return null;
    }
    final int mask = Functions.SYNDROME.i(++mN);
    Z k = mLeast;
    while ((mask & Functions.SYNDROME.i(k)) != 0 || !mUsed.add(k)) {
      k = k.add(1);
    }
    while (mUsed.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return k;
  }
}
