package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a237.A237048;

/**
 * A285891 Triangle read by rows: T(n,k) = n*A237048(n,k).
 * @author Gregory Morse
 */
public class A285891 extends Sequence1 {

  private final A237048 mA = new A237048();
  private int mN = 0;
  private int mK = 0;
  private int mLength = 0;

  @Override
  public Z next() {
    if (++mK > mLength) {
      ++mN;
      mK = 1;
      if (mN == (mLength + 1L) * (mLength + 2) / 2) {
        ++mLength;
      }
    }
    return mA.next().multiply(mN);
  }
}
