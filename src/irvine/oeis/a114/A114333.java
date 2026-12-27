package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A114333 Integers K with prime sum of the first K factorials of odd numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A114333 extends FiniteSequence {

  /** Construct the sequence. */
  public A114333() {
    super(1, FINITE, new Z[0]);
    // The sum at k = 53 and every later summand are divisible by 107.
    Z sum = Z.ZERO;
    for (int k = 1; k < 53; ++k) {
      sum = sum.add(Functions.FACTORIAL.z(2 * k - 1));
      if (sum.isProbablePrime()) {
        add(Z.valueOf(k));
      }
    }
  }
}
