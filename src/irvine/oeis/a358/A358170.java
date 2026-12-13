package irvine.oeis.a358;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A358170
 * @author Gregory Morse
 */
public class A358170 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A358170() {
    super(0, 0, p -> CompositionParts.heinz(CompositionParts.prefixSums(p)));
  }
}
