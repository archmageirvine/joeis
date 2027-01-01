package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A285211 Numbers k that share no digits with the k-th triangular number.
 * @author Gregory Morse
 */
public class A285211 extends Sequence1 {

  private long mN;
  private long mT;

  private static int digits(long n) {
    int mask = 0;
    while (n > 0) {
      mask |= 1 << (n % 10);
      n /= 10;
    }
    return mask;
  }

  @Override
  public Z next() {
    do {
      mT = Math.addExact(mT, ++mN);
    } while ((digits(mN) & digits(mT)) != 0);
    return Z.valueOf(mN);
  }
}
