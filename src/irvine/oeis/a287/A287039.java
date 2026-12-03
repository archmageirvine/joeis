package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a286.A286794;

/**
 * A287039 Row sums of A286782.
 * @author Gregory Morse
 */
public class A287039 extends Sequence0 {

  private final A286794 mSums = new A286794();
  private long mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mSums.next().multiply(2 * mN - 1);
  }
}
