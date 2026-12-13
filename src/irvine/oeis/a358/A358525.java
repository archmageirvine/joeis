package irvine.oeis.a358;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A358525 Number of distinct permutations of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A358525 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358525() {
    super(0, 0, p -> CompositionParts.permutations(p));
  }
}
