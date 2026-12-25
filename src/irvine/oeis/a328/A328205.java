package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A328205 Numbers m such that m and m+1 are consecutive factorial base Niven numbers (A118363).
 * @author Gregory Morse
 */
public class A328205 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      int k = 0;
      while (k < 2 && (mN + k) % FactorialDigitArithmetic.sum(mN + k) == 0) {
        ++k;
      }
      if (k == 2) {
        return Z.valueOf(mN);
      }
    }
  }
}
