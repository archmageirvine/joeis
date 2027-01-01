package irvine.oeis.a178;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A178350 Semiprimes with both a prime number of 0's and a prime number of 1's in their binary representations.
 * @author Gregory Morse
 */
public class A178350 extends FilterSequence {

  /** Construct the sequence. */
  public A178350() {
    super(1, new A001358(), n -> Predicates.PRIME.is(n.bitCount()) && Predicates.PRIME.is(n.bitLength() - n.bitCount()));
  }
}
