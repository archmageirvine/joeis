package irvine.oeis.a357;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357134
 * @author Gregory Morse
 */
public class A357134 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357134() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.expandParts(p)));
  }
}
