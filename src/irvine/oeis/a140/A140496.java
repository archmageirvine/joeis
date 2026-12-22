package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A140496 a(n) = p - number of digits of p^4, where p = n-th prime.
 * @author Gregory Morse
 */
public class A140496 extends LambdaSequence {

  /** Construct the sequence. */
  public A140496() {
    super(1, n ->
      Functions.PRIME.z(n).subtract(Math.max(1, Functions.DIGIT_LENGTH.i(10, Functions.PRIME.z(n)
        .pow(4)))));
  }
}
