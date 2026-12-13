package irvine.oeis.a358;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A358170 Heinz number of the partial sums of the n-th composition in standard order (A066099).
 * @author Gregory Morse
 */
public class A358170 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358170() {
    super(0, 0, p -> CompositionParts.heinz(CompositionParts.prefixSums(p)));
  }
}
