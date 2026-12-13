package irvine.oeis.a237;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237517
 * @author Gregory Morse
 */
public class A237517 extends LambdaSequence {

  /** Construct the sequence. */
  public A237517() {
    super(1, n -> QuadraticFibonacci.periodGrowth(1, Z.valueOf(n)));
  }
}
