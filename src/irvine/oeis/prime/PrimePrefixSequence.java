package irvine.oeis.prime;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;

/**
 * Primes formed by initial segments of a decimal digit sequence.
 * @author Gregory Morse
 */
public class PrimePrefixSequence extends FiniteSequence {

  /**
   * Construct the known prefix of the sequence.
   * @param digits decimal digits in order
   * @param terms number of primes to generate
   */
  public PrimePrefixSequence(final Sequence digits, final int terms) {
    super(1, BRIEF, new Z[0]);
    Z prefix = Z.ZERO;
    for (int k = 0; k < terms; ++k) {
      do {
        prefix = prefix.multiply(10).add(digits.next());
      } while (!prefix.bigIntegerValue().isProbablePrime(100));
      add(prefix);
    }
  }
}
