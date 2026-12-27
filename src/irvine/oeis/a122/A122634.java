package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122634 t(n)_n where t() = triangular numbers A000217.
 * @author Gregory Morse
 */
public class A122634 extends LambdaSequence {

  /** Construct the sequence. */
  public A122634() {
    super(1, n -> A122618.read(Functions.TRIANGULAR.z(n), Z.valueOf(n)));
  }
}
