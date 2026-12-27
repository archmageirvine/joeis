package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A122630 a(n) = F(n)_F(n) where F() = Fibonacci numbers A000045.
 * @author Gregory Morse
 */
public class A122630 extends LambdaSequence {

  /** Construct the sequence. */
  public A122630() {
    super(1, n -> A122618.read(Functions.FIBONACCI.z(n)));
  }
}
