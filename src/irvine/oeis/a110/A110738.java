package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110738 a(n) = common ratio for row n in A112668.
 * @author Gregory Morse
 */
public class A110738 extends LambdaSequence {

  /** Construct the sequence. */
  public A110738() {
    super(1, A110738::ratio);
  }

  /**
   * Least nontrivial common ratio, with 1 for the singleton row.
   * @param n row length
   * @return common ratio
   */
  public static Z ratio(final long n) {
    if (n == 1) {
      return Z.ONE;
    }
    final Z len = Z.valueOf(n);
    Z k = Z.TWO;
    while (!k.modPow(len, len.multiply(k.subtract(1))).equals(Z.ONE)) {
      k = k.add(1);
    }
    return k;
  }
}
