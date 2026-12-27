package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A162237 Primes p such that p^2+3*p+1 is not prime.
 * @author Gregory Morse
 */
public class A162237 extends FilterSequence {

  /** Construct the sequence. */
  public A162237() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.isProbablePrime() && (!n.square().add(n.multiply(3)).add(1).isProbablePrime()));
  }
}
