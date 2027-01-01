package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A152727 Smallest positive non-divisor of the n-th Fibonacci number (A000045).
 * @author Gregory Morse
 */
public class A152727 extends LambdaSequence {

  /** Construct the sequence. */
  public A152727() {
    super(1, n -> {
      final Z fn = Functions.FIBONACCI.z(n);
      long k = 2;
      while (fn.mod(k) == 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
