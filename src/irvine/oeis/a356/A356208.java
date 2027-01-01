package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a133.A133388;

/**
 * A356208 a(n) is the number of occurrences of n in A133388.
 * @author Gregory Morse
 */
public class A356208 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long k = 0; k <= mN; ++k) {
      if (A133388.largest(mN * mN + k * k) == mN) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
