package irvine.oeis.a348;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000607;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348323 Number of partitions of n into two or more primes.
 * @author Gregory Morse
 */
public class A348323 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348323() {
    super(0, new A000607(), (n, t) -> n == 0 ? Z.ZERO : Predicates.PRIME.is(n) ? t.subtract(1) : t);
  }
}
