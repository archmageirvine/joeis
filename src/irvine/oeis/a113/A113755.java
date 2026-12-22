package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A113755 Sequence implicit in Jaroma's corollary to Nagura's theorem on primes.
 * @author Gregory Morse
 */
public class A113755 extends LambdaSequence {

  /** Construct the sequence. */
  public A113755() {
    super(1, n -> new Q(6, 5).pow(n).subtract(Functions.PRIME.z(n)).floor());
  }
}
