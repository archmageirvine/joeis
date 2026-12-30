package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a033.A033950;

/**
 * A345211 Numbers with the same number of odd / even, refactorable divisors.
 * @author Gregory Morse
 */
public class A345211 extends Sequence1 {

  private final A033950 mRefactorable = new A033950();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      mN += 2;
      int balance = 0;
      for (final Z d : Jaguar.factor(mN).divisors()) {
        if (mRefactorable.is(d)) {
          balance += d.isEven() ? 1 : -1;
        }
      }
      if (balance == 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
