package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122636 a(n) = {2^n}_n.
 * @author Gregory Morse
 */
public class A122636 extends LambdaSequence {

  /** Construct the sequence. */
  public A122636() {
    super(1, n -> A122618.read(Z.ONE.shiftLeft(n), Z.valueOf(n)));
  }
}
