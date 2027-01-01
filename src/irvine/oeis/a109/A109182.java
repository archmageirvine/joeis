package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A109182 Numbers k such that the k-th and (k+1)-th primes have the same sum of squares of digits.
 * @author Gregory Morse
 */
public class A109182 extends Sequence1 {

  private final A000040 mSeq = new A000040();
  private Z mPrevious = Functions.DIGIT_SUM_SQUARES.z(mSeq.next());
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z prev = mPrevious;
      mPrevious = Functions.DIGIT_SUM_SQUARES.z(mSeq.next());
      if (mPrevious.equals(prev)) {
        return Z.valueOf(mN);
      }
    }
  }
}
