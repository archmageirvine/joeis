package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A357361 Smallest number k such that A345112(k) = n.
 * @author Gregory Morse
 */
public class A357361 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // Testing a given first hitting time needs only that many iterations.
    for (long k = 1; ; ++k) {
      Z v = Z.valueOf(k);
      for (int j = 1; j <= mN; ++j) {
        v = v.add(Functions.ROTATE_LEFT.z(v));
        if (v.equals(Functions.REVERSE.z(v))) {
          if (j == mN) {
            return Z.valueOf(k);
          }
          break;
        }
      }
    }
  }
}
