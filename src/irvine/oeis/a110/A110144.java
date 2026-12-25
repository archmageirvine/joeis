package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110144 Terms of A110142 at positions p(n)+1, where p(n) = A000041(n) is the number of partitions of n; a(n) = A110142(p(n)+1) for n&gt;=1, with a(0) = 1.
 * @author Gregory Morse
 */
public class A110144 extends LambdaSequence {

  /** Construct the sequence. */
  public A110144() {
    super(0, A110144::compute);
  }

  private static Z compute(final long n) {
    final long k = n / 2;
    if ((n & 1) == 1) {
      return Functions.FACTORIAL.z(k + 1).multiply(Z.TWO.pow(k + 1));
    }
    return n == 0 ? Z.ONE : Functions.FACTORIAL.z(k - 1).multiply(Z.TWO.pow(k - 1)).multiply(3);
  }
}
