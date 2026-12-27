package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122666 a(n) = n_d(n) where d() = A000005.
 * @author Gregory Morse
 */
public class A122666 extends LambdaSequence {

  /** Construct the sequence. */
  public A122666() {
    super(1, n -> A122618.read(Z.valueOf(n), Functions.SIGMA0.z(n)));
  }
}
