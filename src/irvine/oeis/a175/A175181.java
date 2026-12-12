package irvine.oeis.a175;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175181
 * @author Gregory Morse
 */
public class A175181 extends LambdaSequence {

  /** Construct the sequence. */
  public A175181() {
    super(1, n -> QuadraticFibonacci.period(2, Z.valueOf(n)));
  }
}
