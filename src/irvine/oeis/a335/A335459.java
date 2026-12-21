package irvine.oeis.a335;

import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000142;
import irvine.oeis.a336.A336107;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335459 Number of permutations of the prime indices of n! with at least one non-singleton run.
 * @author Gregory Morse
 */
public class A335459 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335459() {
    super(0, new A000142(), f -> A336107.nonseparated(CompositionParts.primeExponents(f)));
  }
}
