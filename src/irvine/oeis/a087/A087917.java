package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087917 Number of unordered ways to write n as a sum of 3 odious numbers (A000069).
 * @author Sean A. Irvine
 */
public class A087917 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long sum = 0;
    for (long i = 1; i < mN; ++i) {
      if (Functions.THUE_MORSE.l(i) != 0) {
        for (long j = i; i + j < mN; ++j) {
          if (mN - i >= 2 * j && Functions.THUE_MORSE.l(j) != 0) {
            sum += Functions.THUE_MORSE.l(mN - i - j);
          }
        }
      }
    }
    return Z.valueOf(sum);
  }
}
