package irvine.oeis.a357;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357134 Take the k-th composition in standard order for each part k of the n-th composition in standard order; then set a(n) to be the index (in standard order) of the concatenation.
 * @author Gregory Morse
 */
public class A357134 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357134() {
    super(0, 0, p -> CompositionParts.rank(CompositionParts.expandParts(p)));
  }
}
