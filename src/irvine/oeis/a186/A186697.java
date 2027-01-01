package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A186697 Next Fibonacci number after n-th prime number.
 * @author Gregory Morse
 */
public class A186697 extends LambdaSequence {

  /** Construct the sequence. */
  public A186697() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      int k = 2;
      while (Functions.FIBONACCI.z(k).compareTo(p) <= 0) {
        ++k;
      }
      return Functions.FIBONACCI.z(k);
    });
  }
}
