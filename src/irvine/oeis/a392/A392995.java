package irvine.oeis.a392;

import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionShapeChains;

/**
 * A392995 Number of plane partitions with multiplicities of parts matching the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A392995 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A392995() {
    super(1, 1, new CompositionShapeChains(2)::count);
  }
}
