package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162564 a(n) is the smallest positive integer neither coprime to n! nor a divisor of n!.
 * @author Gregory Morse
 */
public class A162564 extends LambdaSequence {

  /** Construct the sequence. */
  public A162564() {
    super(2, n -> n < 4 ? Z.FOUR : n < 6 ? Z.NINE : Functions.NEXT_PRIME.z(n).multiply2());
  }
}
