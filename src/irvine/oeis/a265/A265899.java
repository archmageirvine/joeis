package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A265899 After a(1) = 1, positions of descents in A265894.
 * @author Gregory Morse
 */
public class A265899 extends Sequence1 {

  private final A265894 mDigits = new A265894();
  private Z mPrevious = mDigits.next();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z before = mPrevious;
      mPrevious = mDigits.next();
      if (mPrevious.compareTo(before) <= 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
