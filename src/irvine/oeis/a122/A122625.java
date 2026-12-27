package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122625 a(n) = n_{n^2}.
 * @author Gregory Morse
 */
public class A122625 extends LambdaSequence {

  /** Construct the sequence. */
  public A122625() {
    super(1, n -> A122618.read(Z.valueOf(n), Z.valueOf(n).square()));
  }
}
