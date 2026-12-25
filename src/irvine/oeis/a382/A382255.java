package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382255 Heinz number of the partition corresponding to run lengths in the bits of n.
 * @author Gregory Morse
 */
public class A382255 extends LambdaSequence {

  /** Construct the sequence. */
  public A382255() {
    super(0, A382255::encode);
  }

  private static Z encode(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    long x = n;
    long bit = x & 1;
    int length = 0;
    Z result = Z.ONE;
    while (x != 0) {
      if ((x & 1) != bit) {
        result = result.multiply(Functions.PRIME.z(length));
        length = 0;
        bit ^= 1;
      }
      ++length;
      x >>>= 1;
    }
    return result.multiply(Functions.PRIME.z(length));
  }
}
