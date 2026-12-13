package irvine.oeis.a226;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226209 Zeckendorf distance between n and n+2.
 * @author Gregory Morse
 */
public class A226209 extends LambdaSequence {

  /** Construct the sequence. */
  public A226209() {
    super(1, n -> FibonacciWord.distance(Z.valueOf(n), Z.valueOf(n).add(2)));
  }
}
