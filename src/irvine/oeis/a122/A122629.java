package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122629 n_F(n) where F() = Fibonacci numbers A000045.
 * @author Gregory Morse
 */
public class A122629 extends LambdaSequence {

  /** Construct the sequence. */
  public A122629() {
    super(1, n -> A122618.read(Z.valueOf(n), Functions.FIBONACCI.z(n)));
  }
}
