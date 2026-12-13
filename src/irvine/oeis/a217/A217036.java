package irvine.oeis.a217;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217036 Term preceding the first zero in the Fibonacci numbers modulo n.
 * @author Gregory Morse
 */
public class A217036 extends LambdaSequence {

  /** Construct the sequence. */
  public A217036() {
    super(2, n -> QuadraticFibonacci.residue(1, QuadraticFibonacci.rank(1, Z.valueOf(n), 1).subtract(1), Z.valueOf(n)));
  }
}
