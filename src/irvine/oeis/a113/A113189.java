package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A113189 Number of times that Fibonacci(n)-Fibonacci(i) is prime for i=0..n-3.
 * @author Gregory Morse
 */
public class A113189 extends LambdaSequence {

  /** Construct the sequence. */
  public A113189() {
    super(3, n -> {
      final Z v = Functions.FIBONACCI.z(n);
      long count = 0;
      for (long k = 0; k <= n - 3; ++k) {
        if (v.subtract(Functions.FIBONACCI.z(k)).isProbablePrime()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
