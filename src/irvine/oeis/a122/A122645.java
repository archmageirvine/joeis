package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A122645 a(n) = phi(n)_phi(n) where phi() = A000010.
 * @author Gregory Morse
 */
public class A122645 extends LambdaSequence {

  /** Construct the sequence. */
  public A122645() {
    super(1, n -> A122618.read(Functions.PHI.z(n)));
  }
}
