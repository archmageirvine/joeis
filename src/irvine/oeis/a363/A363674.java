package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363674 T(n,k) is the decimal equivalent of the n-bit inverted Gray code for k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=2^n-1, read by rows.
 * @author Gregory Morse
 */
public class A363674 extends LambdaSequence {

  /** Construct the sequence. */
  public A363674() {
    super(0, n -> {
      final long size = Long.highestOneBit(n + 1);
      return Z.valueOf(size - 1).subtract(Functions.GRAY_ENCODE.z(n + 1 - size));
    });
  }
}
