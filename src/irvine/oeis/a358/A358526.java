package irvine.oeis.a358;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A358526 Numbers k whose prime indices have a different number of permutations than any number less than k.
 * @author Gregory Morse
 */
public class A358526 extends Sequence1 {
  private final Set<Z> mCounts = new HashSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!mCounts.add(PrimeIndexProfiles.permutations(mN)));
    return mN;
  }
}
