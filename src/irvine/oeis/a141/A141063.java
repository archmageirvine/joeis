package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141063 a(n) = n mod (sum of digits of prime(n)).
 * @author Gregory Morse
 */
public class A141063 extends LambdaSequence {

  /** Construct the sequence. */
  public A141063() {
    super(1, n -> Z.valueOf(n).mod(Functions.DIGIT_SUM.z(10, Functions.PRIME.z(n))));
  }
}
