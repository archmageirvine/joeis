package irvine.oeis.a339;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A339215 Primorial-base self numbers: numbers not of the form k + A276150(k).
 * @author Gregory Morse
 */
public class A339215 extends Sequence1 {

  private final Set<Z> mFuture = new HashSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      mFuture.add(mN.add(PrimorialDigits.sum(mN)));
      if (!mFuture.remove(mN)) {
        return mN;
      }
    }
  }
}
