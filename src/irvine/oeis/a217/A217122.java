package irvine.oeis.a217;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A217122 a(n) = (number of 1's in binary expansion of n)th positive number not among the previous terms.
 * @author Gregory Morse
 */
public class A217122 extends Sequence1 {

  private final List<Z> mUnused = new ArrayList<>();
  private long mN = 0;
  private long mMax = 0;

  @Override
  public Z next() {
    final int w = Long.bitCount(++mN);
    while (mUnused.size() < w) {
      mUnused.add(Z.valueOf(++mMax));
    }
    return mUnused.remove(w - 1);
  }
}
