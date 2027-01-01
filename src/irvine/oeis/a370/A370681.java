package irvine.oeis.a370;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A370681 a(n) is the alternating sum of the unitary divisors of n, when these divisors are starting with n and decreasing.
 * @author Gregory Morse
 */
public class A370681 extends LambdaSequence {

  /** Construct the sequence. */
  public A370681() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisorsSorted()) {
        sum = d.subtract(sum);
      }
      return sum;
    });
  }
}
