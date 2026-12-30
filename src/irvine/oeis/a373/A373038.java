package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A373038 In the binary expansion of any nonnegative number n, say with Hamming weight w, reverse the order of the w rightmost bits.
 * @author Gregory Morse
 */
public class A373038 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final long n = ++mN;
    final int weight = Long.bitCount(n);
    return Z.valueOf(((n >>> weight) << weight) | (Long.reverse(n) >>> (Long.SIZE - weight)));
  }
}
