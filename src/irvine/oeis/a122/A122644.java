package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122644 n_phi(n) where phi() = A000010.
 * @author Gregory Morse
 */
public class A122644 extends LambdaSequence {

  /** Construct the sequence. */
  public A122644() {
    super(1, n -> A122618.read(Z.valueOf(n), Functions.PHI.z(n)));
  }
}
