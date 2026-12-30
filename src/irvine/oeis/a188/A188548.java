package irvine.oeis.a188;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A188548 The sum of the divisors of n in base-2 lunar arithmetic.
 * @author Gregory Morse
 */
public class A188548 extends LambdaSequence {

  /** Construct the sequence. */
  public A188548() {
    super(1, n -> {
      // If the lowest bit of the cofactor is k, the divisor is a submask
      // of n >> k. Each such shift is itself a lunar divisor.
      long sum = n;
      for (int k = 1; k <= Long.numberOfTrailingZeros(n); ++k) {
        sum |= n >>> k;
      }
      return new Z(Long.toBinaryString(sum));
    });
  }
}
