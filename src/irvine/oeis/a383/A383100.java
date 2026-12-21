package irvine.oeis.a383;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382877;

/**
 * A383100 Numbers whose prime indices have no permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383100 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383100() {
    super(1, 1, new A382877(), t -> t.isZero());
  }
}
