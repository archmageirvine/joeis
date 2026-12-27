package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122633 F(n)_n where F() = Fibonacci numbers A000045.
 * @author Gregory Morse
 */
public class A122633 extends LambdaSequence {

  /** Construct the sequence. */
  public A122633() {
    super(1, n -> A122618.read(Functions.FIBONACCI.z(n), Z.valueOf(n)));
  }
}
