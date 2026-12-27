package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122646 phi(n)_n where phi() = A000010.
 * @author Gregory Morse
 */
public class A122646 extends LambdaSequence {

  /** Construct the sequence. */
  public A122646() {
    super(1, n -> A122618.read(Functions.PHI.z(n), Z.valueOf(n)));
  }
}
