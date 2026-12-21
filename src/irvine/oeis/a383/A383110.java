package irvine.oeis.a383;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382877;

/**
 * A383110 Numbers whose prime indices have a permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383110 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383110() {
    super(1, 1, new A382877(), t -> !t.isZero());
  }
}
