package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A402171 Binary sequence of Kamae and Xue: a(n) is the bit b for which a(1), ..., a(n-1), b has fewer pairs of equal blocks of consecutive terms, with b = 0 in a tie.
 * @author Sean A. Irvine
 */
public class A402171 extends Sequence1 {

  // After Alper Ferudun

  private long mN = -1;
  private final LongDynamicByteArray mW = new LongDynamicByteArray();
  private LongDynamicLongArray mL = new LongDynamicLongArray();

  @Override
  public Z next() {
    ++mN;
    long sum0 = 0;
    long sum1 = 0;
    for (long j = 0; j < mN; ++j) {
      if (mW.get(j) == 0) {
        sum0 += 1L + mL.get(j);
      } else {
        sum1 += 1L + mL.get(j);
      }
    }
    // Choose 0 in case of a tie
    final int b = sum0 <= sum1 ? 0 : 1;
    final LongDynamicLongArray nextL = new LongDynamicLongArray();
    for (int j = 0; j < mN; ++j) {
      if (mW.get(j) == b) {
        nextL.set(j + 1, mL.get(j) + 1);
      }
    }
    mW.set(mN, (byte) b);
    mL = nextL;
    return Z.valueOf(b);
  }
}
