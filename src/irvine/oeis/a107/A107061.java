package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A107061 a(n) = smallest number m &gt; 0 such that n*prime(n)+m is a prime.
 * @author Gregory Morse
 */
public class A107061 extends LambdaSequence {

  /** Construct the sequence. */
  public A107061() {
    super(1, n ->
      Functions.NEXT_PRIME.z(Functions.PRIME.z(n).multiply(n).add(1).subtract(1))
        .subtract(Functions.PRIME.z(n).multiply(n)));
  }
}
