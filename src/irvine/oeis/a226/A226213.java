package irvine.oeis.a226;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226213 Zeckendorf distance between n and 2^n.
 * @author Gregory Morse
 */
public class A226213 extends LambdaSequence {

  /** Construct the sequence. */
  public A226213() {
    super(1, n -> FibonacciWord.distance(Z.valueOf(n), Z.ONE.shiftLeft(n)));
  }
}
