package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087726 Number of elements X in the matrix ring M_2(Z_n) such that X^2 == 0 mod n.
 * @author Sean A. Irvine
 */
public class A087726 extends Sequence1 {

  // After Manfred Scheucher

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    long cnt = 0;
    for (long a = 0; a < mN; ++a) {
      for (long b = 0; b < mN; ++b) {
        for (long c = 0; c < mN; ++c) {
          if ((a * a + b * c) % mN != 0) {
            continue;
          }
          for (long d = 0; d < mN; ++d) {
            if ((b * c + d * d) % mN != 0) {
              continue;
            }
            if ((a * b + b * d) % mN != 0) {
              continue;
            }
            if ((a * c + c * d) % mN != 0) {
              continue;
            }
            ++cnt;
          }
        }
      }
    }
    return Z.valueOf(cnt);
  }
}
