package irvine.oeis.a174;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A174903 Number of divisors d of n such that d&lt;e&lt;2*d for at least another divisor e of n.
 * @author Gregory Morse
 */
public class A174903 extends LambdaSequence {

  /** Construct the sequence. */
  public A174903() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      long count = 0;
      for (int k = 1; k < d.length; ++k) {
        if (d[k].compareTo(d[k - 1].multiply2()) < 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
