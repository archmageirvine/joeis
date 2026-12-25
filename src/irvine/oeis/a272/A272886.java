package irvine.oeis.a272;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A272886 Number of distinct Fibonacci numbers among the contiguous substrings of the binary digits of n.
 * @author Gregory Morse
 */
public class A272886 extends LambdaSequence {

  /** Construct the sequence. */
  public A272886() {
    super(1, A272886::compute);
  }

  private static Z compute(final long n) {
    return Z.valueOf(BinarySubwords.values(Long.toBinaryString(n)).stream().filter(A272886::isFibonacci).count());
  }

  private static boolean isFibonacci(final Z k) {
    final Z s = k.square().multiply(5);
    return s.add(4).isSquare() || (s.compareTo(Z.FOUR) >= 0 && s.subtract(4).isSquare());
  }
}
