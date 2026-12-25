package irvine.oeis.a185;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.WythoffRows.Array;

/**
 * A185737 Accumulation array of the Wythoff array, read by antidiagonals.
 * @author Gregory Morse
 */
public class A185737 extends Array {

  private static Z sumFloors(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final Z m = CR.PHI.multiply(n).floor().subtract(n);
    return Binomial.binomial(n + 1, 2).add(m.multiply(n)).subtract(sumFloors(m.longValueExact()));
  }

  private static Z sum(final long n, final long k) {
    return sumFloors(n).multiply(Functions.FIBONACCI.z(k + 3).subtract(2))
      .add(Binomial.binomial(n, 2).multiply(Functions.FIBONACCI.z(k + 2).subtract(1)));
  }

  /** Construct the sequence. */
  public A185737() {
    super(A185737::sum);
  }
}
