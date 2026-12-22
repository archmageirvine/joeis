package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A383392 Numbers k such that (sigma(k) + sigma(k + sigma(k))) / k is an integer where sigma(k) = A000203(k) is the sum of the divisors of k.
 * @author Gregory Morse
 */
public class A383392 extends FilterSequence {

  /** Construct the sequence. */
  public A383392() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n).add(Functions.SIGMA.z(1, n.add(Functions.SIGMA.z(1, n))))
        .mod(n).equals(Z.valueOf(0)));
  }
}
