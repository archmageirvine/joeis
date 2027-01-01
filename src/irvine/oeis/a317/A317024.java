package irvine.oeis.a317;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317024 Lexicographically earliest sequence of positive terms such that for any distinct i and j, lcm(a(i), a(i+1)) and lcm(a(j), a(j+1)) are distinct.
 * @author Gregory Morse
 */
public class A317024 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mLast = null;

  @Override
  public Z next() {
    Z k = Z.ONE;
    if (mLast != null) {
      while (!mUsed.add(Functions.LCM.z(mLast, k))) {
        k = k.add(1);
      }
    }
    mLast = k;
    return k;
  }
}
