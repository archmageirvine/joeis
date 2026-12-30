package irvine.oeis.a366;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A366979 Number of divisors of n less than or equal to d(n).
 * @author Gregory Morse
 */
public class A366979 extends LambdaSequence {

  /** Construct the sequence. */
  public A366979() {
    super(1, n -> {
      final Z[] divisors = Jaguar.factor(n).divisors();
      Z sum = Z.ZERO;
      for (final Z d : divisors) {
        if (d.compareTo(Z.valueOf(divisors.length)) <= 0) {
          sum = sum.add(Z.ONE);
        }
      }
      return sum;
    });
  }
}
