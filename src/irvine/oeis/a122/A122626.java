package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122626 a(n) = {n^2}_{n^2}.
 * @author Gregory Morse
 */
public class A122626 extends LambdaSequence {

  /** Construct the sequence. */
  public A122626() {
    super(1, n -> A122618.read(Z.valueOf(n).square()));
  }
}
