package irvine.oeis.a139;

import java.util.TreeSet;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A139795 Least m such that k&gt;=m implies phi(k)&gt;=n (where phi is the Euler totient function, sequence A000010).
 * @author Gregory Morse
 */
public class A139795 extends Sequence1 {

  private long mN = 0;
  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final TreeSet<Z> preimages = InverseEuler.inversePhi(mN - 1);
    if (!preimages.isEmpty()) {
      mMax = mMax.max(preimages.last());
    }
    return mMax.add(1);
  }
}
