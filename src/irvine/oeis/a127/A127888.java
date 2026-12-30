package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a375.A375694;

/**
 * A127888 If X_1,...,X_n is a partition of a 6n-set X into 6-blocks then a(n) is equal to the number of permutations f of X such that f(X_i)&lt;&gt;X_i, (i=1,...n).
 * @author Gregory Morse
 */
public class A127888 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return A375694.count(++mN, 6).multiply(Functions.FACTORIAL.z(6).pow(mN));
  }
}
