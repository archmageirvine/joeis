package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096068 Concatenated in binary representation: largest proper divisor of n and smallest prime factor of n.
 * @author Gregory Morse
 */
public class A096068 extends LambdaSequence {

  /** Construct the sequence. */
  public A096068() {
    super(1, n -> {
      final long p = n == 1 ? 1 : Functions.LPF.l(n);
      return Z.valueOf(n / p).shiftLeft(Long.SIZE - Long.numberOfLeadingZeros(p)).add(p);
    });
  }
}
