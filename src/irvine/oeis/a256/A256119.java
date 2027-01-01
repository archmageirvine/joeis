package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256119 Least number p that is zero or an odd prime, such that n - p is a generalized pentagonal number.
 * @author Gregory Morse
 */
public class A256119 extends LambdaSequence {

  /** Construct the sequence. */
  public A256119() {
    super(0, n -> {
      long p = 0;
      while (p <= n) {
        if (Z.valueOf(n - p).multiply(24).add(1).isSquare()) {
          return Z.valueOf(p);
        }
        p = p == 0 ? 3 : Functions.NEXT_PRIME.l(p);
      }
      throw new UnsupportedOperationException();
    });
  }
}
