package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A103803 Primes p such that both 2p - 15 and 2p + 15 are primes.
 * @author Gregory Morse
 */
public class A103803 extends FilterSequence {

  /** Construct the sequence. */
  public A103803() {
    super(1, new LambdaSequence(11, Z::valueOf), n ->
      n.isProbablePrime() && n.multiply(2).add(15).isProbablePrime() && n.multiply(2)
        .subtract(15).isProbablePrime());
  }
}
