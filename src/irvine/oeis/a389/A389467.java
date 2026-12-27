package irvine.oeis.a389;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003961;

/**
 * A389467 Number of natural numbers in range [n .. A003961(n)-1] that are coprime to n.
 * @author Gregory Morse
 */
public class A389467 extends Sequence1 {

  private final A003961 mShift = new A003961();
  private long mN = 0;

  @Override
  public Z next() {
    final Z top = mShift.next().subtract(1);
    final Z bottom = Z.valueOf(mN++);
    Z count = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      count = count.add(top.divide(d).subtract(bottom.divide(d)).multiply(Functions.MOBIUS.i(d)));
    }
    return count;
  }
}
