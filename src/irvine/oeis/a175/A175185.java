package irvine.oeis.a175;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175185 Pisano period of the 6-Fibonacci numbers A005668.
 * @author Gregory Morse
 */
public class A175185 extends LambdaSequence {

  /** Construct the sequence. */
  public A175185() {
    super(1, n -> QuadraticFibonacci.period(6, Z.valueOf(n)));
  }
}
