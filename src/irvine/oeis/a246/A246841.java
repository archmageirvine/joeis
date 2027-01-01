package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a240.A240979;

/**
 * A246841 Sum of digits of all the anti-divisors of n.
 * @author Gregory Morse
 */
public class A246841 extends LambdaSequence {

  /** Construct the sequence. */
  public A246841() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : A240979.antiDivisors(n)) {
        sum = sum.add(Functions.DIGIT_SUM.z(d));
      }
      return sum;
    });
  }
}
