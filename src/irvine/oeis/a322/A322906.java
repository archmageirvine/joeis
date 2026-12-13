package irvine.oeis.a322;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322906 The number of zeros in the fundamental Pisano period of the 3-Fibonacci numbers A006190 modulo n.
 * @author Gregory Morse
 */
public class A322906 extends LambdaSequence {

  /** Construct the sequence. */
  public A322906() {
    super(1, n -> QuadraticFibonacci.zeros(3, Z.valueOf(n)));
  }
}
