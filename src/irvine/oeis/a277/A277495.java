package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277495 a(1) = 1; a(n) = n if a(n-1) = 1; otherwise, a(n) = digit sum (n written in base a(n-1)).
 * @author Gregory Morse
 */
public class A277495 extends Sequence1 {

  private long mN = 0;
  private long mA = 1;

  @Override
  public Z next() {
    ++mN;
    mA = mA == 1 ? mN : Functions.DIGIT_SUM.l(mA, mN);
    return Z.valueOf(mA);
  }
}
