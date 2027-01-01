package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A229511 Numbers k whose arithmetic derivative (k') is a triangular number.
 * @author Gregory Morse
 */
public class A229511 extends FilterSequence {

  /** Construct the sequence. */
  public A229511() {
    super(0, new A001477(), n -> Predicates.TRIANGULAR.is(Functions.ARD.z(n)));
  }
}
