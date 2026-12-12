package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128861 Let p = n-th odd prime; a(n) = number of primitive roots of p which might be expected to be relatively prime to p-1, that is, a(n) = phi(p-1)^2/(p-1) rounded to the nearest integer.
 * @author Gregory Morse
 */
public class A128861 extends LambdaSequence {

  /** Construct the sequence. */
  public A128861() {
    super(1, n -> count(Functions.PRIME.l(n + 1)));
  }

  private static Z count(final long p) {
    return Functions.PHI.z(p - 1).square().multiply(2).add(p - 1).divide(Z.valueOf(p - 1).multiply(2));
  }
}
