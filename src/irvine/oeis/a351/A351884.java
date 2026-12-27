package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;

/**
 * A351884 Irregular triangle read by rows: T(n,k) is the number of sets of lists with distinct block sizes (as in A088311(n)) and containing exactly k lists.
 * @author Gregory Morse
 */
public class A351884 extends Sequence0 {

  private final A008289 mCounts = new A008289();
  private int mN = -1;
  private int mK = 0;
  private Z mFactorial = Z.ONE;

  @Override
  public Z next() {
    if (++mK * (mK + 1L) > 2L * mN) {
      mK = 0;
      if (++mN == 0) {
        return Z.ONE;
      }
      mFactorial = mFactorial.multiply(mN);
      return Z.ZERO;
    }
    // Distinct list sizes determine their order, leaving n! assignments.
    return mFactorial.multiply(mCounts.next());
  }
}
