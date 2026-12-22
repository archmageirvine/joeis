package irvine.oeis.a318;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A318959 Primes p (&gt; 2) such that p - 2 and p - 1 are nonsquarefree.
 * @author Gregory Morse
 */
public class A318959 extends FilterSequence {

  /** Construct the sequence. */
  public A318959() {
    super(1, new A000040(), n ->
      (!Predicates.SQUARE_FREE.is(n.subtract(2))) && (!Predicates.SQUARE_FREE.is(n.subtract(1))));
  }
}
