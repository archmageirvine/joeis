package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373026 a(n) is the least positive integer k such that 3*n^2 + 2*n - k is a square.
 * @author Gregory Morse
 */
public class A373026 extends LambdaSequence {

  /** Construct the sequence. */
  public A373026() {
    super(1, n -> {
      final Z m = Z.valueOf(n).square().multiply(3).add(Z.TWO.multiply(n)).subtract(1);
      return m.add(1).subtract(Functions.SQRT.z(m).square());
    });
  }
}
