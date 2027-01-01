package irvine.oeis.a173;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A173347 Fibonacci numbers with both a prime number of 0's and a prime number of 1's in their binary representations.
 * @author Gregory Morse
 */
public class A173347 extends FilterSequence {

  /** Construct the sequence. */
  public A173347() {
    super(1, new A000045(), n -> Predicates.PRIME.is(n.bitCount()) && Predicates.PRIME.is(n.bitLength() - n.bitCount()));
  }
}
