package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122627 a(n) = n_t(n) where t() = triangular numbers A000217.
 * @author Gregory Morse
 */
public class A122627 extends LambdaSequence {

  /** Construct the sequence. */
  public A122627() {
    super(1, n -> A122618.read(Z.valueOf(n), Functions.TRIANGULAR.z(n)));
  }
}
