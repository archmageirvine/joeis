package irvine.oeis.a345;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.lattice.EisensteinSpiral;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A345435 Represent the ring of Eisenstein integers E = {x+y*omega: x, y rational integers, omega = exp(2*Pi*i/3)} by the cells of a hexagonal grid; number the cells of the grid along a counterclockwise hexagonal spiral, with the cells 0, 1 numbered 0, 1. Sequence lists the index numbers of the cells which are 0 or a prime in E.
 * @author Gregory Morse
 */
public class A345435 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = -1;

  @Override
  public Z next() {
    if (mN < 0) {
      return Z.valueOf(++mN);
    }
    while (true) {
      final long norm = EisensteinSpiral.point(++mN).norm();
      if (mPrime.isPrime(norm)) {
        return Z.valueOf(mN);
      }
      final long p = Functions.SQRT.l(norm);
      if (p * p == norm && p % 3 == 2 && mPrime.isPrime(p)) {
        return Z.valueOf(mN);
      }
    }
  }
}
