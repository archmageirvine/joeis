package irvine.oeis.a367;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A367750 a(1,2) = 1,2. let i,j represent a(n-2), a(n-1) respectively and let M(i) = {i,j}. For n &gt; 2, if one of i,j is prime (p), and the other (m) is not, then if p!|m, a(n) is the least novel multiple of p. If p|m, a(n) = p*m. If both terms in M are nonprime a(n) is the least novel multiple of the smallest prime which does not divide i*j.
 * @author Gregory Morse
 */
public class A367750 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A367750() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final boolean a = Predicates.PRIME.is(i);
    if (a || Predicates.PRIME.is(j)) {
      final Z p = a ? i : j;
      return (a ? j : i).mod(p).isZero() ? i.multiply(j) : multiple(p);
    }
    return multiple(firstMissingPrime(i.multiply(j)));
  }
}
