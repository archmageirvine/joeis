package irvine.oeis.a267;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A267107 "Chebyshev's bat permutation": a(1) = 1, a(A080147(n)) = A080148(a(n)), a(A080148(n)) = A080147(a(n)).
 * @author Gregory Morse
 */
public class A267107 extends RecursiveRankPermutation {

  // A080147 and A080148, using a sieve for the large ranks reached by the permutation.
  private static Sequence positions(final int residue) {
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    return new FilterPositionSequence(1, 1, new Sequence1() {
      @Override
      public Z next() {
        return Z.valueOf(primes.nextPrime());
      }
    }, p -> p.mod(4) == residue);
  }

  /** Construct the sequence. */
  public A267107() {
    super(1, positions(1), terms(positions(3)), terms(positions(1)), Recurse.BOTH);
  }
}
