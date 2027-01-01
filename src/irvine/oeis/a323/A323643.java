package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323643 a(n) is the sum of the noncentral divisors of n.
 * @author Gregory Morse
 */
public class A323643 extends LambdaSequence {

  /** Construct the sequence. */
  public A323643() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ZERO;
      for (int k = 0; k < (d.length - 1) / 2; ++k) {
        sum = sum.add(d[k]).add(d[d.length - 1 - k]);
      }
      return sum;
    });
  }
}
