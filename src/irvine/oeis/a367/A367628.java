package irvine.oeis.a367;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367628 Sum of the divisors of n &lt;= tau(n).
 * @author Gregory Morse
 */
public class A367628 extends LambdaSequence {

  /** Construct the sequence. */
  public A367628() {
    super(1, n -> {
      final Z[] divisors = Jaguar.factor(n).divisors();
      Z sum = Z.ZERO;
      for (final Z d : divisors) {
        if (d.compareTo(Z.valueOf(divisors.length)) <= 0) {
          sum = sum.add(d);
        }
      }
      return sum;
    });
  }
}
