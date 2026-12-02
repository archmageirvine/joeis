package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384453 a(n) is the n-th q-factorial number for q=-n.
 * @author Gregory Morse
 */
public class A384453 extends LambdaSequence {

  /** Construct the sequence. */
  public A384453() {
    super(0, n -> {
      Z result = Z.ONE;
      final long limit = (long) n;
      for (long k = 1L; k <= limit; ++k) {
        result = result.multiply(Z.ONE.subtract(Z.valueOf(n).negate().pow(k)).divide(Z.ONE.add(Z.valueOf(n))));
      }
      return result;
    });
  }
}
