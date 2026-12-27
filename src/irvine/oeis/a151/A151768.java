package irvine.oeis.a151;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A151768 Complement of A071786.
 * @author Gregory Morse
 */
public class A151768 extends Sequence1 {

  private final HashSet<Z> mExcluded = new HashSet<>();
  private Z mN = Z.ONE;

  private boolean isProduct(final Z n) {
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(Z.ONE) && d.mod(10) != 0 && !mExcluded.contains(n.divide(d)) && Functions.REVERSE.z(d).isPrime()) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (isProduct(mN));
    mExcluded.add(mN);
    return mN;
  }
}
