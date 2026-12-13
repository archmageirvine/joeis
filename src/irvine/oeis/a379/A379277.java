package irvine.oeis.a379;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionShapeChains;

/**
 * A379277 Number of solid partitions with multiplicities of parts matching the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A379277 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A379277() {
    super(1, 1, new CompositionShapeChains(3)::count);
  }
}
