package irvine.oeis.a143;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A143714 Number of pairs (a,b), 1 &lt;= a &lt;= b &lt;= n, such that (a+b)^2+n^2 is a square.
 * @author Gregory Morse
 */
public class A143714 extends LambdaSequence {

  /** Construct the sequence. */
  public A143714() {
    super(1, n -> {
      final Z square = Z.valueOf(n).square();
      long count = 0;
      // Factor n^2 = (h - a - b)(h + a + b).
      for (final Z d : Jaguar.factor(square).divisorsSorted()) {
        if (d.compareTo(Z.valueOf(n)) >= 0) {
          break;
        }
        final Z diff = square.divide(d).subtract(d);
        if (diff.isEven() && diff.compareTo(Z.valueOf(n).multiply(4)) <= 0) {
          final long sum = diff.divide2().longValueExact();
          count += sum / 2 - Math.max(1, sum - n) + 1;
        }
      }
      return Z.valueOf(count);
    });
  }
}
