package irvine.oeis.a346;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002034;

/**
 * A346088 Smallest divisor d of n for which A002034(d) = A002034(n), where A002034(n) is the smallest positive integer k such that k! is a multiple of n.
 * @author Gregory Morse
 */
public class A346088 extends Sequence1 {

  private final A002034 mKempner = new A002034();
  private long mN = 0;

  @Override
  public Z next() {
    final Z target = mKempner.a(++mN);
    for (final Z d : Jaguar.factor(mN).divisorsSorted()) {
      if (target.equals(mKempner.a(d))) {
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
