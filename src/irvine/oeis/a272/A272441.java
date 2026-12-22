package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272441 Primes with a prime number of binary digits.
 * @author Gregory Morse
 */
public class A272441 extends FilterSequence {

  /** Construct the sequence. */
  public A272441() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(2, n))).isProbablePrime());
  }
}
