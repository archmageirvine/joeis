package irvine.oeis.a187;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187202 The bottom entry in the difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A187202 extends LambdaSequence {

  /** Construct the sequence. */
  public A187202() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = d.length - 1; k > 0; --k) {
        for (int j = 0; j < k; ++j) {
          d[j] = d[j + 1].subtract(d[j]);
        }
      }
      return d[0];
    });
  }
}
