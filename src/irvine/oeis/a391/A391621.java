package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A391621 Number of nonnegative integer sequences whose first sums are the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A391621 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A391621() {
    super(1, 1, p -> Z.valueOf(CompositionFirstSums.preimages(p, 0)));
  }
}
