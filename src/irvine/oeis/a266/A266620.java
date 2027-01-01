package irvine.oeis.a266;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A266620 a(n) = least non-divisor of n!.
 * @author Gregory Morse
 */
public class A266620 extends LambdaSequence {

  /** Construct the sequence. */
  public A266620() {
    super(1, n -> n == 3 ? Z.FOUR : Functions.NEXT_PRIME.z(n));
  }
}
