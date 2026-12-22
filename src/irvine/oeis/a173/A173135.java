package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A173135 Primes other than 3 and 5.
 * @author Gregory Morse
 */
public class A173135 extends LambdaSequence {

  /** Construct the sequence. */
  public A173135() {
    super(1, n ->
      (Z.valueOf(n).compareTo(Z.ONE) > 0) ? Functions.PRIME.z(Z.valueOf(n).add(2)) : Z.TWO);
  }
}
