package irvine.oeis.a072;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A072619 Permutation of natural numbers obtained from the permutation A072088 (zero-based).
 * @author Gregory Morse
 */
public class A072619 extends A072088 {

  private int mN = 0;
  private long mStart = 0;
  private long mSize = 1;
  private long mK = 0;

  @Override
  public Z next() {
    // Each Catalan block starts with a copy of the preceding permutation.
    while (mK == mSize) {
      mStart += mSize;
      mSize = Functions.CATALAN.l(++mN);
      for (long j = 0; j < mK; ++j) {
        super.next();
      }
    }
    ++mK;
    return super.next().subtract(mStart);
  }
}
