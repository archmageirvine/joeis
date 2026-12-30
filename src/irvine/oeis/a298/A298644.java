package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A298644 The indices of the Carlitz compositions (i.e., compositions without adjacent equal parts).
 * @author Gregory Morse
 */
public class A298644 extends Sequence1 {

  private Z mN = Z.ZERO;

  private boolean isCarlitz(final Z n) {
    int prev = 0;
    int run = 1;
    for (int k = 1; k < n.bitLength(); ++k) {
      if (n.testBit(k) == n.testBit(k - 1)) {
        ++run;
      } else {
        if (prev == run) {
          return false;
        }
        prev = run;
        run = 1;
      }
    }
    return prev != run;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!isCarlitz(mN));
    return mN;
  }
}
