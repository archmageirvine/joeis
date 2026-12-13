package irvine.oeis.a226;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226212 Zeckendorf distance between n and floor(n/2).
 * @author Gregory Morse
 */
public class A226212 extends LambdaSequence {

  /** Construct the sequence. */
  public A226212() {
    super(1, n -> FibonacciWord.distance(Z.valueOf(n), Z.valueOf(n / 2)));
  }
}
