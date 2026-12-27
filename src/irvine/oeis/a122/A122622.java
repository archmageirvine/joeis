package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A122622 a(n) = prime(n)_prime(n).
 * @author Gregory Morse
 */
public class A122622 extends LambdaSequence {

  /** Construct the sequence. */
  public A122622() {
    super(1, n -> A122618.read(Functions.PRIME.z(n)));
  }
}
