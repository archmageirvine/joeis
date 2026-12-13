package irvine.oeis.a226;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226211 Zeckendorf distance between n and 2*n.
 * @author Gregory Morse
 */
public class A226211 extends LambdaSequence {

  /** Construct the sequence. */
  public A226211() {
    super(1, n -> FibonacciWord.distance(Z.valueOf(n), Z.valueOf(n).multiply2()));
  }
}
