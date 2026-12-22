package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227760 Numbers n such that A227758(n)  = sigma(sigma(n)) - sigma(n) - n &gt; 0, where sigma(n) = A000203(n) = sum of the divisors of n.
 * @author Gregory Morse
 */
public class A227760 extends FilterSequence {

  /** Construct the sequence. */
  public A227760() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, Functions.SIGMA.z(1, n)).subtract(Functions.SIGMA.z(1, n))
        .subtract(n).signum() > 0);
  }
}
