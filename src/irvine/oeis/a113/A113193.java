package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A113193 Number of times that Lucas(n)-Lucas(i) is prime for i=0..n-3.
 * @author Gregory Morse
 */
public class A113193 extends LambdaSequence {

  /** Construct the sequence. */
  public A113193() {
    super(3, n -> {
      final Z v = Functions.LUCAS.z(n);
      long count = 0;
      for (long k = 0; k <= n - 3; ++k) {
        if (v.subtract(Functions.LUCAS.z(k)).isProbablePrime()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
