package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A324007 Decimal expansion of the sum of reciprocals of the products of 3 consecutive Fibonacci numbers.
 * @author Gregory Morse
 */
public class A324007 extends RapidRationalSum {

  /** Construct the sequence. */
  public A324007() {
    super(0, 1, 1, k -> {
      Z prod = Z.ONE;
      for (int j = 0; j < 3; ++j) {
        prod = prod.multiply(Functions.FIBONACCI.z(k + j));
      }
      return new Q(1, prod);
    });
  }
}
