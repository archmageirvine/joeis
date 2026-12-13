package irvine.oeis.a175;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175184 Pisano period of the 5-Fibonacci numbers, A052918 preceded by 0.
 * @author Gregory Morse
 */
public class A175184 extends LambdaSequence {

  /** Construct the sequence. */
  public A175184() {
    super(1, n -> QuadraticFibonacci.period(5, Z.valueOf(n)));
  }
}
