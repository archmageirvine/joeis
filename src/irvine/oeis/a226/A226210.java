package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226210 a(n) is the Zeckendorf distance between n and Fibonacci(n).
 * @author Gregory Morse
 */
public class A226210 extends LambdaSequence {

  /** Construct the sequence. */
  public A226210() {
    super(1, n -> FibonacciWord.distance(Z.valueOf(n), Functions.FIBONACCI.z(n)));
  }
}
