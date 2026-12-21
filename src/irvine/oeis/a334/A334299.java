package irvine.oeis.a334;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A334299 Number of distinct subsequences (not necessarily contiguous) of compositions in standard order (A066099).
 * @author Gregory Morse
 */
public class A334299 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334299() {
    super(0, 0, CompositionParts::subsequences);
  }
}
