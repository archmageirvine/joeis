package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122623 {2^n}_{2^n}.
 * @author Gregory Morse
 */
public class A122623 extends LambdaSequence {

  /** Construct the sequence. */
  public A122623() {
    super(1, n -> A122618.read(Z.ONE.shiftLeft(n)));
  }
}
