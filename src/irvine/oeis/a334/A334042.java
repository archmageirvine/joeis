package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334042 Write n^2 in binary, interchange 0's and 1's, convert back to decimal.
 * @author Gregory Morse
 */
public class A334042 extends LambdaSequence {

  /** Construct the sequence. */
  public A334042() {
    super(0, n -> {
      final Z square = Z.valueOf(n).square();
      return Z.ONE.shiftLeft(Math.max(1, square.bitLength())).subtract(square).subtract(1);
    });
  }
}
