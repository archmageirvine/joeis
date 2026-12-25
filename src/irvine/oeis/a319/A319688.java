package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319688 Sum of digits when n is represented in phitorial (A001088) base.
 * @author Gregory Morse
 */
public class A319688 extends LambdaSequence {

  /** Construct the sequence. */
  public A319688() {
    super(0, A319688::digitSum);
  }

  private static Z digitSum(final long n) {
    long rest = n;
    long sum = 0;
    for (long j = 3; rest > 0; ++j) {
      final long radix = Functions.PHI.l(j);
      sum += rest % radix;
      rest /= radix;
    }
    return Z.valueOf(sum);
  }
}
