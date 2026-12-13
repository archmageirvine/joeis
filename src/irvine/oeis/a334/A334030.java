package irvine.oeis.a334;

import irvine.oeis.CompositionMultisetCounts;
import irvine.oeis.CompositionPartSequence;

/**
 * A334030 Number of combinatory separations of a multiset whose multiplicities are the parts of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A334030 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334030() {
    super(0, 0, p -> CompositionMultisetCounts.count(p, true));
  }
}
