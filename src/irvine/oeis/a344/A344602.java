package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A344602 Integers whose Hamming weight is triangular.
 * @author Gregory Morse
 */
public class A344602 extends FilterSequence {

  /** Construct the sequence. */
  public A344602() {
    super(1, new A001477(), n -> Predicates.TRIANGULAR.is(n.bitCount()));
  }
}
