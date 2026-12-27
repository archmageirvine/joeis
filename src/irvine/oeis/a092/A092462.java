package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A092462 n times the coefficient of x^n in log[1 + sum(k&gt;=0, x^2^k)].
 * @author Gregory Morse
 */
public class A092462 extends Sequence0 {

  private final Sequence mSeq = new LogarithmicDerivative(1, (n, sum) -> Integer.bitCount(n) == 1 ? Z.ONE : Z.ZERO) { };
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return mSeq.next();
  }
}
