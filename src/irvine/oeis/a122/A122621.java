package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122621 a(n) = n_prime(n).
 * @author Gregory Morse
 */
public class A122621 extends LambdaSequence {

  /** Construct the sequence. */
  public A122621() {
    super(1, n -> A122618.read(Z.valueOf(n), Functions.PRIME.z(n)));
  }
}
