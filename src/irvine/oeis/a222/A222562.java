package irvine.oeis.a222;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A222562 Numbers that are highest in their respective Collatz (3x+1) trajectories only.
 * @author Gregory Morse
 */
public class A222562 extends Sequence1 {

  private final Set<Z> mMaxima = new HashSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      Z max = mN;
      for (Z x = mN; !x.equals(Z.ONE); x = Functions.COLLATZ.z(x)) {
        max = max.max(x);
      }
      if (mMaxima.add(max) && max.equals(mN)) {
        return mN;
      }
    }
  }
}
