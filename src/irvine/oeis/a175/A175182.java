package irvine.oeis.a175;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175182
 * @author Gregory Morse
 */
public class A175182 extends LambdaSequence {

  /** Construct the sequence. */
  public A175182() {
    super(1, n -> QuadraticFibonacci.period(3, Z.valueOf(n)));
  }
}
