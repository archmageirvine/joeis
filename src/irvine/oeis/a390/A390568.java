package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A390568 The number k such that the k-th composition in standard order is the first sums of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A390568 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A390568() {
    super(0, 0, p -> CompositionParts.rank(CompositionFirstSums.firstSums(p)));
  }
}
