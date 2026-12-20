package irvine.oeis.a286;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A286230 Possible differences between consecutive primes p, q satisfying p! == 1 (mod q).
 * @author Georg Fischer
 */
public class A286230 extends Sequence1 {

  private int mD = 0;

  @Override
  public Z next() {
    if (mD == 0) {
      // The twin primes 3 and 5 give gap 2; 1! - 1 has no factorization.
      mD = 2;
      return Z.TWO;
    }
    while (true) {
      mD += 2;
      // Wilson's theorem gives p! = 1 (mod q) iff q divides (d-1)! - 1.
      for (final Z q : Jaguar.factor(Functions.FACTORIAL.z(mD - 1).subtract(1)).toZArray()) {
        if (q.subtract(Functions.PREV_PRIME.z(q)).equals(Z.valueOf(mD))) {
          return Z.valueOf(mD);
        }
      }
    }
  }
}
