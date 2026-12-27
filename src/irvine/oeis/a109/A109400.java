package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109400 For all k: the first k numbers followed by the first k primes.
 * @author Gregory Morse
 */
public class A109400 extends Sequence1 {

  private long mRow = 0;
  private long mK = 0;

  @Override
  public Z next() {
    if (mK == 2 * mRow) {
      ++mRow;
      mK = 0;
    }
    return ++mK <= mRow ? Z.valueOf(mK) : Functions.PRIME.z(mK - mRow);
  }
}
