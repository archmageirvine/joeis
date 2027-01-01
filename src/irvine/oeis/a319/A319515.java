package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319515 Second term of the simple continued fraction of (Sum_{k=1..n} k^k)/(n^n).
 * @author Gregory Morse
 */
public class A319515 extends Sequence1 {

  private Z mSum = Z.ZERO;
  private int mN = 0;

  @Override
  public Z next() {
    final Z term = Z.valueOf(++mN).pow(mN);
    mSum = mSum.add(term);
    return mN == 1 ? Z.ONE : term.divide(mSum.mod(term));
  }
}
