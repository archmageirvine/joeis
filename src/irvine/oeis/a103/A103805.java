package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A103805 Primes p such that 2*p - 27 and 2*p + 27 are positive primes.
 * @author Gregory Morse
 */
public class A103805 extends FilterSequence {

  /** Construct the sequence. */
  public A103805() {
    super(1, new LambdaSequence(17, Z::valueOf), n ->
      n.isProbablePrime() && n.multiply(2).add(27).isProbablePrime() && n.multiply(2)
        .subtract(27).isProbablePrime());
  }
}
