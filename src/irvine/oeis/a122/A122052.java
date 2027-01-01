package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122052 Juxtapose the number of prime divisors of n, n+1, n+2 and n+3 (counted with multiplicity) from n=2.
 * @author Gregory Morse
 */
public class A122052 extends LambdaSequence {

  /** Construct the sequence. */
  public A122052() {
    super(2, n -> {
      final StringBuilder sb = new StringBuilder();
      for (int k = 0; k < 4; ++k) {
        sb.append(Functions.BIG_OMEGA.i(4 * (n - 2) + 2 + k));
      }
      return new Z(sb.toString());
    });
  }
}
