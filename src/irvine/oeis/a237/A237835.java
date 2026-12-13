package irvine.oeis.a237;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237835 a(n) = n*(Pisano period of n) divided by (Pisano period of n^2).
 * @author Gregory Morse
 */
public class A237835 extends LambdaSequence {

  /** Construct the sequence. */
  public A237835() {
    super(1, n -> Z.valueOf(n).divide(QuadraticFibonacci.periodGrowth(1, Z.valueOf(n))));
  }
}
