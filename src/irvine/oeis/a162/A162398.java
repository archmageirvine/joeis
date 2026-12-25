package irvine.oeis.a162;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162398 a(n) = the largest Fibonacci number that when represented in binary is a substring in the binary representation of n.
 * @author Gregory Morse
 */
public class A162398 extends LambdaSequence {

  /** Construct the sequence. */
  public A162398() {
    super(1, A162398::compute);
  }

  private static Z compute(final long n) {
    return BinarySubwords.values(Long.toBinaryString(n)).descendingSet().stream().filter(A162398::isFibonacci).findFirst().orElse(Z.ZERO);
  }

  private static boolean isFibonacci(final Z k) {
    final Z s = k.square().multiply(5);
    return s.add(4).isSquare() || (s.compareTo(Z.FOUR) >= 0 && s.subtract(4).isSquare());
  }
}
