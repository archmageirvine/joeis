package irvine.oeis.a227;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A227742 Fixed points of permutation A227741.
 * @author Gregory Morse
 */
public class A227742 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A227742() {
    super(1, new A227741(), 1);
  }
}
