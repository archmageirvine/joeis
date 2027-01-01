package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.SumRepresentationSequence;

/**
 * A303429 Number of ordered pairs (k, m) of nonnegative integers such that n - 3^k - 5^m can be written as the sum of two squares.
 * @author Gregory Morse
 */
public class A303429 extends Sequence1 {

  private final DirectSequence mPairs = DirectSequence.create(new SumRepresentationSequence(0, Z::square, Z::square));
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long u = 1; u < mN; u *= 3) {
      for (long v = 1; u + v <= mN; v *= 5) {
        if (!mPairs.a(mN - (int) (u + v)).isZero()) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
