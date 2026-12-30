package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376367 Sorted multinomial coefficients greater than 1, including duplicates.
 * @author Gregory Morse
 */
public class A376367 extends Sequence1 {

  private final A376369 mFrequency = new A376369();
  private long mN = 1;
  private long mRemaining = 0;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      ++mN;
      mRemaining = mFrequency.next().longValueExact();
    }
    --mRemaining;
    return Z.valueOf(mN);
  }
}
