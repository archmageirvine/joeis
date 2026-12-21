package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A103804 Primes p such that both 2p +/- 21 are primes.
 * @author Gregory Morse
 */
public class A103804 extends FilterSequence {

  /** Construct the sequence. */
  public A103804() {
    super(1, new A000040(), p -> p.compareTo(Z.TEN) > 0 && p.multiply2().subtract(21).isProbablePrime() && p.multiply2().add(21).isProbablePrime());
  }
}
