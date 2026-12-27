package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122635 a(n) = {n^2}_n.
 * @author Gregory Morse
 */
public class A122635 extends LambdaSequence {

  /** Construct the sequence. */
  public A122635() {
    super(1, n -> A122618.read(Z.valueOf(n).square(), Z.valueOf(n)));
  }
}
