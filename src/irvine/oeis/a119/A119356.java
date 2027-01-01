package irvine.oeis.a119;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A119356 Numbers k such that A000330(k) is squarefree.
 * @author Gregory Morse
 */
public class A119356 extends FilterSequence {

  /** Construct the sequence. */
  public A119356() {
    super(1, new A000027(), n -> Predicates.SQUARE_FREE.is(n.multiply(n.add(1)).multiply(n.multiply2().add(1)).divide(6)));
  }
}
