package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A272930 a(n) is the least k such that sigma(sigma(k)) = n*k, where sigma(n) is the sum of the divisors of n, or 0 if no such k exists.
 * @author Georg Fischer
 */
public class A272930 extends LambdaSequence {

  /** Construct the sequence. */
  public A272930() {
    super(1, n -> {
      // Search for a witness; a failed finite search does not establish zero.
      Z k = Z.ONE;
      while (!Functions.SIGMA.z(Functions.SIGMA.z(k)).equals(k.multiply(n))) {
        k = k.add(1);
      }
      return k;
    });
  }
}
