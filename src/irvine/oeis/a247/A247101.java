package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A247101 Primes p such that 2*(p^2-1) - 1 and 2*(p^2-1) + 1 are also primes.
 * @author Gregory Morse
 */
public class A247101 extends FilterSequence {

  /** Construct the sequence. */
  public A247101() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && n.square().multiply(2).subtract(3).isProbablePrime() && n.square().multiply(2)
        .subtract(1).isProbablePrime());
  }
}
