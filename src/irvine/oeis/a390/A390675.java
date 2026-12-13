package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A390675 Number of integer compositions whose first sums are the (2n)-th composition in standard order.
 * @author Gregory Morse
 */
public class A390675 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A390675() {
    super(new A000027(), n -> CompositionFirstSums.preimages(n.multiply2(), 1));
  }
}
