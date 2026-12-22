package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325181 Number of integer partitions of n such that the difference between the length of the minimal square containing and the maximal square contained in the Young diagram is 1.
 * @author Gregory Morse
 */
public class A325181 extends LambdaSequence {

  private static Z count(final long n) {
    final long r = Functions.SQRT.l(n);
    final long excess = n - r * r;
    return Z.valueOf(excess == 0 ? 0 : 1 + Math.min(excess, 2 * r - excess));
  }

  /** Construct the sequence. */
  public A325181() {
    super(0, A325181::count);
  }
}
