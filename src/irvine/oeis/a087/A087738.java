package irvine.oeis.a087;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087738 Square array: T(n,k) gives n-th number a such that a^(2^k)+1 is prime (a generalized Fermat).
 * @author Sean A. Irvine
 */
public class A087738 extends Sequence0 {

  private final ArrayList<Long> mA = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mA.size()) {
      mA.add(0L);
      mN = 0;
    }
    long b = mA.get(mN);
    while (!Z.valueOf(++b).pow(1L << mN).add(1).isProbablePrime()) {
      // do nothing
    }
    mA.set(mN, b);
    return Z.valueOf(b);
  }
}
