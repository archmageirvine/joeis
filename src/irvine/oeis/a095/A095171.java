package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095171 Number of multiples of n in the n-th row of the triangle A095167.
 * @author Gregory Morse
 */
public class A095171 extends Sequence1 {

  private final A095167 mSeq = new A095167();
  private int mN;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (int k = 0; k < mN; ++k) {
      if (mSeq.next().mod(mN) == 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
