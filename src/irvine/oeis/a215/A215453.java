package irvine.oeis.a215;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215453 a(n) = least k&gt;0 such that n^n divides Fibonacci(k).
 * @author Gregory Morse
 */
public class A215453 extends LambdaSequence {

  /** Construct the sequence. */
  public A215453() {
    super(1, n -> QuadraticFibonacci.rank(1, Z.valueOf(n), Math.toIntExact(n)));
  }
}
