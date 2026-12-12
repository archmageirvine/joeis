package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006450;
import irvine.oeis.a056.A056239;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;

/**
 * A316153 Heinz numbers of integer partitions of prime numbers into a prime number of prime parts.
 * @author Gregory Morse
 */
public class A316153 extends FilterSequence {

  /** Construct the sequence. */
  public A316153() {
    super(1, new PrimeMultiplicativeClosureSequence(1, new A006450()),
      n -> Functions.BIG_OMEGA.z(n).isProbablePrime()
        && new A056239().a(n).isProbablePrime());
  }
}
