package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.FibonacciWord;
import irvine.oeis.LambdaSequence;

/**
 * A226215 Zeckendorf distance between n! and (n+1)!.
 * @author Gregory Morse
 */
public class A226215 extends LambdaSequence {

  /** Construct the sequence. */
  public A226215() {
    super(1, n -> FibonacciWord.distance(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(n + 1)));
  }
}
