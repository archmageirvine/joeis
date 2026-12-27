package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290249 Numbers that are the sum of distinct primorial numbers (A002110) (not including 1).
 * @author Gregory Morse
 */
public class A290249 extends LambdaSequence {

  /** Construct the sequence. */
  public A290249() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (int k = 0; (n >>> k) != 0; ++k) {
        if (((n >>> k) & 1) != 0) {
          sum = sum.add(Functions.PRIMORIAL_COUNT.z(k + 1));
        }
      }
      return sum;
    });
  }
}
