package irvine.oeis.a175;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175183 Pisano period of the 4-Fibonacci numbers A001076.
 * @author Gregory Morse
 */
public class A175183 extends LambdaSequence {

  /** Construct the sequence. */
  public A175183() {
    super(1, n -> QuadraticFibonacci.period(4, Z.valueOf(n)));
  }
}
