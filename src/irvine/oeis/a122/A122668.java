package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122668 a(n) = d(n)_n where d() = A000005.
 * @author Gregory Morse
 */
public class A122668 extends LambdaSequence {

  /** Construct the sequence. */
  public A122668() {
    super(1, n -> A122618.read(Functions.SIGMA0.z(n), Z.valueOf(n)));
  }
}
