package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A317273 Number of permutations of [n*(n+1)/2] whose lengths of increasing runs are the positive integers from 1 to n.
 * @author Gregory Morse
 */
public class A317273 extends Sequence0 {

  private final A317166 mCounter = new A317166();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounter.count(Z.ONE.shiftLeft(mN).subtract(1), mN * (mN + 1) / 2);
  }
}
