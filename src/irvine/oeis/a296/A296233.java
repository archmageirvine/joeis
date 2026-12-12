package irvine.oeis.a296;

import java.util.HashSet;
import java.util.List;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A296233 Numbers k such that U(i) is not isomorphic to U(k) for all i &lt; k, where U(k) is the multiplicative group of integers modulo k.
 * @author Gregory Morse
 */
public class A296233 extends Sequence1 {

  private final HashSet<List<Z>> mSeen = new HashSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      if (mSeen.add(UnitGroup.invariantFactors(mN))) {
        return mN;
      }
    }
  }
}
