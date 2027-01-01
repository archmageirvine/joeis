package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A280105 a(n) = prime(Fibonacci(n)) written in base 2.
 * @author Gregory Morse
 */
public class A280105 extends LambdaSequence {

  /** Construct the sequence. */
  public A280105() {
    super(1, n -> new Z(Functions.PRIME.z(Functions.FIBONACCI.z(n)).toString(2)));
  }
}
