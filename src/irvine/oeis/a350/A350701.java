package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350701 a(n) is the number of squares strictly between Fibonacci(n) and Fibonacci(n+1).
 * @author Gregory Morse
 */
public class A350701 extends LambdaSequence {

  /** Construct the sequence. */
  public A350701() {
    super(0, n ->
      (Z.valueOf(n)
        .compareTo(Z.ONE) <= 0) ? Z.ZERO : Functions.SQRT.z(Functions.FIBONACCI.z(Z.valueOf(n).add(1))
        .subtract(1)).subtract(Functions.SQRT.z(Functions.FIBONACCI.z(n))));
  }
}
