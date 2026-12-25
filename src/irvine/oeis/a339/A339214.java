package irvine.oeis.a339;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A339214 Factorial-base self numbers: numbers not of the form k + A034968(k).
 * @author Gregory Morse
 */
public class A339214 extends Sequence1 {

  private final Set<Z> mFuture = new HashSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      mFuture.add(mN.add(FactorialDigitArithmetic.sum(mN)));
      if (!mFuture.remove(mN)) {
        return mN;
      }
    }
  }
}
