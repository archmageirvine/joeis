package irvine.oeis.a402;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A402487 Total number of prime leaves in the binary partition tree of n, where each composite node k is split into floor(k/2) and ceiling(k/2).
 * @author Sean A. Irvine
 */
public class A402487 extends CachedSequence {

  /** Construct the sequence. */
  public A402487() {
    super(2, Long.class, (self, n) -> Predicates.PRIME.is(n) ? Z.ONE : self.a(n / 2).add(self.a((n + 1) / 2)));
  }
}
