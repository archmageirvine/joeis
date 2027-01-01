package irvine.oeis.a269;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A269333 Smallest number such that the sum of the digits of n * a(n) is greater than n.
 * @author Gregory Morse
 */
public class A269333 extends LambdaSequence {

  /** Construct the sequence. */
  public A269333() {
    super(1, n -> {
      Z k = Z.ONE;
      while (Functions.DIGIT_SUM.l(k.multiply(n)) <= n) {
        k = k.add(1);
      }
      return k;
    });
  }
}
