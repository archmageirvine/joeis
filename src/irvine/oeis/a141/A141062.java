package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A141062 a(n) = (prime(n) - 1) mod (sum of digits of prime(n)).
 * @author Gregory Morse
 */
public class A141062 extends LambdaSequence {

  /** Construct the sequence. */
  public A141062() {
    super(1, n ->
      Functions.PRIME.z(n).subtract(1).mod(Functions.DIGIT_SUM.z(10, Functions.PRIME.z(n))));
  }
}
