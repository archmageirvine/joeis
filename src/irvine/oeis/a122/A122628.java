package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A122628 a(n) = t(n)_t(n) where t() = triangular numbers A000217.
 * @author Gregory Morse
 */
public class A122628 extends LambdaSequence {

  /** Construct the sequence. */
  public A122628() {
    super(1, n -> A122618.read(Functions.TRIANGULAR.z(n)));
  }
}
