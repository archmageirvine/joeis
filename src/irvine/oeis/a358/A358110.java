package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001008;
import irvine.oeis.a355.A355090;

/**
 * A358110 Indices of the harmonic numbers in the Stern-Brocot sequence (A002487).
 * @author Gregory Morse
 */
public class A358110 extends Sequence0 {

  private final A001008 mH = new A001008();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    final Q h = mH.nextQ();
    return A355090.index(h.num(), h.den());
  }
}
