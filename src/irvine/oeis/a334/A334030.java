package irvine.oeis.a334;

import irvine.oeis.CompositionMultisetCounts;
import irvine.oeis.CompositionPartSequence;

/**
 * A334030
 * @author Gregory Morse
 */
public class A334030 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334030() {
    super(0, 0, p -> CompositionMultisetCounts.count(p, true));
  }
}
