package irvine.oeis.a334;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A334300 Number of distinct nonempty subsequences (not necessarily contiguous) in the n-th composition in standard order (A066099).
 * @author Gregory Morse
 */
public class A334300 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334300() {
    super(0, 0, p -> CompositionParts.subsequences(p).subtract(1));
  }
}
