package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A224872 Numbers k such that prime(k)*pi(k)+1 is prime.
 * @author Gregory Morse
 */
public class A224872 extends FilterSequence {

  /** Construct the sequence. */
  public A224872() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).multiply(Functions.PRIME_PI.z(n)).add(1).isProbablePrime());
  }
}
