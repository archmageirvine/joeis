package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A390991 Sum of first sums of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A390991 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A390991() {
    super(0, 0, p -> Z.valueOf(CompositionFirstSums.sumOfFirstSums(p)));
  }
}
