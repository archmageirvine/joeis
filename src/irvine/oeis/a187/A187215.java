package irvine.oeis.a187;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187215 Sum of the elements of the absolute difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A187215 extends LambdaSequence {

  /** Construct the sequence. */
  public A187215() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ZERO;
      for (int k = d.length; k > 0; --k) {
        for (int i = 0; i < k; ++i) {
          sum = sum.add(d[i]);
          if (i + 1 < k) {
            d[i] = d[i + 1].subtract(d[i]).abs();
          }
        }
      }
      return sum;
    });
  }
}
