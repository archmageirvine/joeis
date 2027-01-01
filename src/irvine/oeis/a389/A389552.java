package irvine.oeis.a389;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A389552 Vandermonde determinant of the divisors of n.
 * @author Gregory Morse
 */
public class A389552 extends LambdaSequence {

  /** Construct the sequence. */
  public A389552() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z prod = Z.ONE;
      for (int k = 1; k < d.length; ++k) {
        for (int i = 0; i < k; ++i) {
          prod = prod.multiply(d[k].subtract(d[i]));
        }
      }
      return prod;
    });
  }
}
