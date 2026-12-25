package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371208 Number of minimum vertex colorings in the complement of the wheel graph on n nodes.
 * @author Gregory Morse
 */
public class A371208 extends LambdaSequence {
  /** Construct the sequence. */
  public A371208() {
    super(4, n -> {
      if (n == 4) {
        return Z.ONE;
      }
      final Z base = Functions.FACTORIAL.z((n - 1) / 2).multiply(n - 1);
      return (n & 1) == 0 ? base.multiply(n / 2).multiply(n / 2) : base;
    });
  }
}
