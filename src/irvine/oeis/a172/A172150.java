package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A172150 Smallest Fibonacci number divisible by 2^(2*n).
 * @author Gregory Morse
 */
public class A172150 extends LambdaSequence {

  /** Construct the sequence. */
  public A172150() {
    super(1, n -> Functions.FIBONACCI.z(Z.THREE.shiftLeft(n == 1 ? 1 : 2 * n - 2)));
  }
}
