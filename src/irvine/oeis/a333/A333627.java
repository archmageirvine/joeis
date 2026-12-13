package irvine.oeis.a333;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333627 The a(n)-th composition in standard order is the sequence of run-lengths of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A333627 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333627() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLengths(p)));
  }
}
