package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A352629 Number of ways to write n as a^2 + 2*b^2 + c^4 + 9*d^4 + 3*c^2*d^2, where a,b,c,d are nonnegative integers.
 * @author Gregory Morse
 */
public class A352629 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long d = 0; 9 * d * d * d * d <= mN; ++d) {
      for (long c = 0; ; ++c) {
        final long r = mN - c * c * c * c - 9 * d * d * d * d - 3 * c * c * d * d;
        if (r < 0) {
          break;
        }
        for (long b = 0; 2 * b * b <= r; ++b) {
          if (Z.valueOf(r - 2 * b * b).isSquare()) {
            ++count;
          }
        }
      }
    }
    return Z.valueOf(count);
  }
}
