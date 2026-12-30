package irvine.oeis.a160;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000796;

/**
 * A160262 a(n)=c-th digit of A000796(n) where c=n-th composite.
 * @author Gregory Morse
 */
public class A160262 extends FilterSequence {

  /** Construct the sequence. */
  public A160262() {
    super(1, new A000796(), 1, (k, d) -> k > 1 && !Predicates.PRIME.is(k));
  }
}
