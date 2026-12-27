package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A353174 Irregular table T(n, k), n &gt;= 0, k = 0..A352502(n)-1; the n-th row lists in ascending order the numbers k in 0..n such that k and n-k can be added without carries in balanced ternary.
 * @author Gregory Morse
 */
public class A353174 extends Sequence0 {

  private long mRow = 0;
  private long mK = -1;

  @Override
  public Z next() {
    while (true) {
      if (++mK > mRow) {
        ++mRow;
        mK = 0;
      }
      if (BalancedTernaryArithmetic.compatible(mK, mRow - mK)) {
        return Z.valueOf(mK);
      }
    }
  }
}
