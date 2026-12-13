package irvine.oeis.a333;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333219 Heinz number of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A333219 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333219() {
    super(1, 0, p -> CompositionParts.heinz(p));
  }
}
