package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126688 Lowest base in which n has distinct digits.
 * @author Gregory Morse
 */
public class A126688 extends LambdaSequence {

  /** Construct the sequence. */
  public A126688() {
    super(1, n -> {
      long b = 2;
      while (Functions.DIGIT_LENGTH.i(b, n) != Functions.DISTINCT_DIGIT_COUNT.i(b, n)) {
        ++b;
      }
      return Z.valueOf(b);
    });
  }
}
