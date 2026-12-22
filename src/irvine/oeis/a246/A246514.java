package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A246514 Number of composite numbers between prime(n) and 2*prime(n) exclusive.
 * @author Gregory Morse
 */
public class A246514 extends LambdaSequence {

  /** Construct the sequence. */
  public A246514() {
    super(1, n ->
      Functions.PRIME.z(n).add(n).subtract(1).subtract(Functions.PRIME_PI.z(Functions.PRIME.z(n)
        .multiply(2))));
  }
}
