package irvine.oeis.a187;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A187831 Smallest number m &gt; n such that n occurs in Collatz trajectory starting with m; a(0) = 1 by convention.
 * @author Gregory Morse
 */
public class A187831 extends Sequence0 {

  private final Map<Z, Z> mFirst = new HashMap<>();
  private Z mN = Z.NEG_ONE;
  private Z mM = Z.ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isZero()) {
      return Z.ONE;
    }
    while (!mFirst.containsKey(mN)) {
      mM = mM.add(1);
      Z x = mM;
      while (!x.isOne()) {
        x = Functions.COLLATZ.z(x);
        if (x.compareTo(mM) < 0 && x.compareTo(mN) >= 0) {
          mFirst.putIfAbsent(x, mM);
        }
      }
    }
    return mFirst.remove(mN);
  }
}
