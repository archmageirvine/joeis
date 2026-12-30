package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A367824 Array read by ascending antidiagonals: A(n, k) is the numerator of (R(n) - k)/(n + k), where R(n) is the digit reversal of n, with A(0, 0) = 1.
 * @author Gregory Morse
 */
public class A367824 extends BoundedLambdaArray {

  /**
   * Select the array.
   * @param denominator return the reduced denominator
   */
  protected A367824(final boolean denominator) {
    super(0, 0, 0, 1, (n, k) -> {
      if (n == 0 && k == 0) {
        return Z.ONE;
      }
      final Q q = new Q(Functions.REVERSE.z(n).subtract(k), Z.valueOf((long) n + k));
      return denominator ? q.den() : q.num();
    });
  }

  /** Construct the sequence. */
  public A367824() {
    this(false);
  }
}
