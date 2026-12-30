package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A102648 a(n) is the number of primes p between 0 and 99 such that 100*n+p is also prime.
 * @author Gregory Morse
 */
public class A102648 extends LambdaSequence {

  /** Construct the sequence. */
  public A102648() {
    super(1, n -> {
      final Z start = Z.valueOf(n).multiply(100);
      long count = 0;
      for (long p = 2; p < 100; p = Functions.NEXT_PRIME.l(p)) {
        if (start.add(p).isProbablePrime()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
