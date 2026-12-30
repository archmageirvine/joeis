package irvine.oeis.a333;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333301 a(1) = 1, a(2) = 2. For n&gt;2, if a(n-1) is odd, a(n) = a(n-1) + a(n-2), and otherwise a(n) is the smallest missing number.
 * @author Gregory Morse
 */
public class A333301 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mOlder = Z.ONE;
  private Z mLast = Z.ZERO;

  @Override
  public Z next() {
    final Z t = mUsed.size() >= 2 && mLast.isOdd() ? mLast.add(mOlder) : mLeast;
    mUsed.add(t);
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mOlder = mLast;
    mLast = t;
    return t;
  }
}
