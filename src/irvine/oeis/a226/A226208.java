package irvine.oeis.a226;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226208 Zeckendorf distance between n and n+1.
 * @author Gregory Morse
 */
public class A226208 extends LambdaSequence {

  /** Construct the sequence. */
  public A226208() {
    super(1, n -> FibonacciWord.distance(Z.valueOf(n), Z.valueOf(n).add(1)));
  }
}
