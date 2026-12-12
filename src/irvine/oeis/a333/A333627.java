package irvine.oeis.a333;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333627
 * @author Gregory Morse
 */
public class A333627 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333627() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.runLengths(p)));
  }
}
