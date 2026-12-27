package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122624 a(n) = n_{2^n}.
 * @author Gregory Morse
 */
public class A122624 extends LambdaSequence {

  /** Construct the sequence. */
  public A122624() {
    super(1, n -> A122618.read(Z.valueOf(n), Z.ONE.shiftLeft(n)));
  }
}
