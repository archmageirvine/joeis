package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A174267 Primes p such that 5^p - 4 is also prime.
 * @author Georg Fischer
 */
public class A174267 extends FilterSequence {

  /** Construct the sequence. */
  public A174267() {
    super(1, new A000040(), p -> Z.FIVE.pow(p).subtract(4).isProbablePrime());
  }
}
