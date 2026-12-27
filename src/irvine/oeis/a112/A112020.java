package irvine.oeis.a112;

import irvine.math.predicate.Predicates;
import irvine.oeis.SparseRationalProductSequence;

/**
 * A112020 Number of partitions of n into distinct semiprimes.
 * @author Gregory Morse
 */
public class A112020 extends SparseRationalProductSequence {

  /** Construct the sequence. */
  public A112020() {
    super(0, new Term[] {new Term(k -> k, k -> Predicates.SEMIPRIME.is(k) ? 1 : 0)}, new Term[0]);
  }
}
